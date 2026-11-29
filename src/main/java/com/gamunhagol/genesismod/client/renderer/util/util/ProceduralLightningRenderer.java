package com.gamunhagol.genesismod.client.renderer.util.util;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class ProceduralLightningRenderer {

    public static void renderRadialBolts(PoseStack poseStack, MultiBufferSource buffer,
                                         long entitySeed, int tickCount,
                                         int maxSlots, float spawnChance,
                                         int minLifeTicks, int maxLifeTicks,
                                         float minLength, float maxLength,
                                         int segments, float radius, float jitterStrength,
                                         float coreR, float coreG, float coreB,
                                         float glowR, float glowG, float glowB, float glowAlpha) {
        renderRadialBolts(poseStack, buffer, entitySeed, tickCount,
                0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F,
                maxSlots, spawnChance, minLifeTicks, maxLifeTicks,
                minLength, maxLength, segments, radius, jitterStrength,
                coreR, coreG, coreB, glowR, glowG, glowB, glowAlpha);
    }

    public static void renderRadialBolts(PoseStack poseStack, MultiBufferSource buffer,
                                         long entitySeed, int tickCount,
                                         float minX, float minY, float minZ,
                                         float maxX, float maxY, float maxZ,
                                         int maxSlots, float spawnChance,
                                         int minLifeTicks, int maxLifeTicks,
                                         float minLength, float maxLength,
                                         int segments, float radius, float jitterStrength,
                                         float coreR, float coreG, float coreB,
                                         float glowR, float glowG, float glowB, float glowAlpha) {
        if (maxSlots <= 0 || spawnChance <= 0.0F) return;

        VertexConsumer consumer = buffer.getBuffer(RenderType.lightning());
        Matrix4f matrix = poseStack.last().pose();

        for (int s = 0; s < maxSlots; s++) {
            long slotBaseSeed = entitySeed * 1315423911L + (long) s * 2654435761L;
            RandomSource slotInitRand = RandomSource.create(slotBaseSeed);

            int cycleLength = minLifeTicks + slotInitRand.nextInt(Math.max(1, maxLifeTicks - minLifeTicks + 1));
            int phaseOffset = slotInitRand.nextInt(cycleLength);

            int shiftedTick = tickCount + phaseOffset;
            int cycleIndex = shiftedTick / cycleLength;

            long strikeSeed = slotBaseSeed ^ ((long) cycleIndex * 97531L);
            RandomSource random = RandomSource.create(strikeSeed);

            if (random.nextFloat() > spawnChance) {
                continue;
            }

            float axisT = random.nextFloat();
            Vector3f origin = new Vector3f(
                    Mth.lerp(axisT, minX, maxX),
                    Mth.lerp(axisT, minY, maxY),
                    Mth.lerp(axisT, minZ, maxZ)
            );

            float dx = random.nextFloat() * 2.0F - 1.0F;
            float dy = random.nextFloat() * 2.0F - 1.0F;
            float dz = random.nextFloat() * 2.0F - 1.0F;

            Vector3f dir = new Vector3f(dx, dy, dz);
            if (dir.lengthSquared() < 1.0E-4F) {
                dir.set(0.0F, 1.0F, 0.0F);
            } else {
                dir.normalize();
            }

            float lengthBias = random.nextFloat() * random.nextFloat();
            float length = minLength + lengthBias * (maxLength - minLength);

            int dynamicSegments = Math.max(3, Math.round(segments * (0.5F + lengthBias * 0.8F)));

            drawBranch(matrix, consumer, random, origin, dir,
                    length, dynamicSegments, radius, jitterStrength,
                    coreR, coreG, coreB, 0.95F,
                    glowR, glowG, glowB, glowAlpha, true);
        }
    }

    public static void renderBurstBolts(PoseStack poseStack, MultiBufferSource buffer,
                                        long seed, float progress,
                                        int minBolts, int maxBolts,
                                        float minLength, float maxLength,
                                        int segments, float radius, float jitterStrength,
                                        float coreR, float coreG, float coreB,
                                        float glowR, float glowG, float glowB, float glowAlpha) {
        if (progress < 0.0F || progress >= 1.0F) return;

        RandomSource random = RandomSource.create(seed);
        VertexConsumer consumer = buffer.getBuffer(RenderType.lightning());
        Matrix4f matrix = poseStack.last().pose();

        int boltCount = minBolts + random.nextInt(Math.max(1, maxBolts - minBolts + 1));

        float extendRatio = Mth.clamp(progress * 3.0F, 0.25F, 1.0F);
        float fadeRatio = 1.0F - progress;
        float currentRadius = radius * (0.35F + 0.65F * fadeRatio);
        float currentCoreAlpha = 0.95F * fadeRatio;
        float currentGlowAlpha = glowAlpha * fadeRatio;

        for (int b = 0; b < boltCount; b++) {
            float dx = random.nextFloat() * 2.0F - 1.0F;
            float dy = random.nextFloat() * 2.0F - 1.0F;
            float dz = random.nextFloat() * 2.0F - 1.0F;

            Vector3f dir = new Vector3f(dx, dy, dz);
            if (dir.lengthSquared() < 1.0E-4F) {
                dir.set(0.0F, 1.0F, 0.0F);
            } else {
                dir.normalize();
            }

            float targetLength = minLength + random.nextFloat() * (maxLength - minLength);
            float currentLength = targetLength * extendRatio;

            drawBranch(matrix, consumer, random, new Vector3f(0.0F, 0.0F, 0.0F), dir,
                    currentLength, segments, currentRadius, jitterStrength,
                    coreR, coreG, coreB, currentCoreAlpha,
                    glowR, glowG, glowB, currentGlowAlpha, true);
        }
    }

    private static void drawBranch(Matrix4f matrix, VertexConsumer consumer, RandomSource random,
                                   Vector3f start, Vector3f dir, float length, int segments,
                                   float radius, float jitterStrength,
                                   float coreR, float coreG, float coreB, float coreAlpha,
                                   float glowR, float glowG, float glowB, float glowAlpha,
                                   boolean allowFork) {
        Vector3f upRef = Math.abs(dir.y) > 0.9F ? new Vector3f(1.0F, 0.0F, 0.0F) : new Vector3f(0.0F, 1.0F, 0.0F);
        Vector3f tangent1 = new Vector3f(dir).cross(upRef).normalize();
        Vector3f tangent2 = new Vector3f(dir).cross(tangent1).normalize();

        float[] px = new float[segments + 1];
        float[] py = new float[segments + 1];
        float[] pz = new float[segments + 1];

        px[0] = start.x;
        py[0] = start.y;
        pz[0] = start.z;

        float offset1 = 0.0F;
        float offset2 = 0.0F;

        for (int i = 1; i <= segments; i++) {
            float dist = length * ((float) i / segments);

            offset1 += (random.nextFloat() * 2.0F - 1.0F) * jitterStrength;
            offset2 += (random.nextFloat() * 2.0F - 1.0F) * jitterStrength;

            px[i] = start.x + dir.x * dist + tangent1.x * offset1 + tangent2.x * offset2;
            py[i] = start.y + dir.y * dist + tangent1.y * offset1 + tangent2.y * offset2;
            pz[i] = start.z + dir.z * dist + tangent1.z * offset1 + tangent2.z * offset2;

            if (allowFork && i > 0 && i < segments && random.nextFloat() < 0.3F) {
                Vector3f forkDir = new Vector3f(dir)
                        .add(tangent1.x * (random.nextFloat() * 1.4F - 0.7F),
                                tangent1.y * (random.nextFloat() * 1.4F - 0.7F),
                                tangent1.z * (random.nextFloat() * 1.4F - 0.7F))
                        .add(tangent2.x * (random.nextFloat() * 1.4F - 0.7F),
                                tangent2.y * (random.nextFloat() * 1.4F - 0.7F),
                                tangent2.z * (random.nextFloat() * 1.4F - 0.7F))
                        .normalize();

                drawBranch(matrix, consumer, random,
                        new Vector3f(px[i], py[i], pz[i]),
                        forkDir,
                        length * (0.35F + random.nextFloat() * 0.35F),
                        Math.max(2, segments / 2),
                        radius * 0.55F,
                        jitterStrength * 0.75F,
                        coreR, coreG, coreB, coreAlpha,
                        glowR, glowG, glowB, glowAlpha,
                        false);
            }
        }

        renderUniformBolt(matrix, consumer, px, py, pz, tangent1, tangent2, segments, radius * 2.1F, glowR, glowG, glowB, glowAlpha);
        renderUniformBolt(matrix, consumer, px, py, pz, tangent1, tangent2, segments, radius, coreR, coreG, coreB, coreAlpha);
    }

    private static void renderUniformBolt(Matrix4f matrix, VertexConsumer consumer,
                                          float[] px, float[] py, float[] pz,
                                          Vector3f t1, Vector3f t2, int segments,
                                          float radius, float r, float g, float b, float a) {
        float ux = t1.x * radius, uy = t1.y * radius, uz = t1.z * radius;
        float vx = t2.x * radius, vy = t2.y * radius, vz = t2.z * radius;

        for (int i = 0; i < segments; i++) {
            float c0x = px[i], c0y = py[i], c0z = pz[i];
            float c1x = px[i + 1], c1y = py[i + 1], c1z = pz[i + 1];

            addQuad(matrix, consumer,
                    c0x - ux + vx, c0y - uy + vy, c0z - uz + vz,
                    c0x + ux + vx, c0y + uy + vy, c0z + uz + vz,
                    c1x + ux + vx, c1y + uy + vy, c1z + uz + vz,
                    c1x - ux + vx, c1y - uy + vy, c1z - uz + vz,
                    r, g, b, a);
            addQuad(matrix, consumer,
                    c0x + ux - vx, c0y + uy - vy, c0z + uz - vz,
                    c0x - ux - vx, c0y - uy - vy, c0z - uz - vz,
                    c1x - ux - vx, c1y - uy - vy, c1z - uz - vz,
                    c1x + ux - vx, c1y + uy - vy, c1z + uz - vz,
                    r, g, b, a);
            addQuad(matrix, consumer,
                    c0x + ux + vx, c0y + uy + vy, c0z + uz + vz,
                    c0x + ux - vx, c0y + uy - vy, c0z + uz - vz,
                    c1x + ux - vx, c1y + uy - vy, c1z + uz - vz,
                    c1x + ux + vx, c1y + uy + vy, c1z + uz + vz,
                    r, g, b, a);
            addQuad(matrix, consumer,
                    c0x - ux - vx, c0y - uy - vy, c0z - uz - vz,
                    c0x - ux + vx, c0y - uy + vy, c0z - uz + vz,
                    c1x - ux + vx, c1y - uy + vy, c1z - uz + vz,
                    c1x - ux - vx, c1y - uy - vy, c1z - uz - vz,
                    r, g, b, a);
        }
    }

    private static void addQuad(Matrix4f matrix, VertexConsumer consumer,
                                float x1, float y1, float z1,
                                float x2, float y2, float z2,
                                float x3, float y3, float z3,
                                float x4, float y4, float z4,
                                float r, float g, float b, float a) {
        consumer.vertex(matrix, x1, y1, z1).color(r, g, b, a).endVertex();
        consumer.vertex(matrix, x2, y2, z2).color(r, g, b, a).endVertex();
        consumer.vertex(matrix, x3, y3, z3).color(r, g, b, a).endVertex();
        consumer.vertex(matrix, x4, y4, z4).color(r, g, b, a).endVertex();
    }
}
