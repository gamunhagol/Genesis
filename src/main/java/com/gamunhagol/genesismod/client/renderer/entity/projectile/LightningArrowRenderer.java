package com.gamunhagol.genesismod.client.renderer.entity.projectile;

import com.gamunhagol.genesismod.client.renderer.util.util.ProceduralLightningRenderer;
import com.gamunhagol.genesismod.world.entity.projectile.miracles.child.LightningArrowEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import org.joml.Matrix4f;

public class LightningArrowRenderer extends EntityRenderer<LightningArrowEntity> {

    public LightningArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(LightningArrowEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if (entity.isHit()) return;

        poseStack.pushPose();

        poseStack.translate(0.0D, entity.getBbHeight() * 0.5D, 0.0D);

        float yaw = Mth.rotLerp(partialTicks, entity.yRotO, entity.getYRot());
        float pitch = Mth.lerp(partialTicks, entity.xRotO, entity.getXRot());

        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F + yaw));
        poseStack.mulPose(Axis.XP.rotationDegrees(pitch));

        int updateInterval = 3;
        long seed = (long) entity.getId() * 31L + (entity.tickCount / updateInterval);
        RandomSource random = RandomSource.create(seed);

        VertexConsumer consumer = buffer.getBuffer(RenderType.lightning());
        Matrix4f matrix = poseStack.last().pose();

        float totalLength = 1.8F;
        int segments = 10;
        float maxJitter = 0.028F;
        float maxRadius = 0.015F;
        float tipRatio = 0.20F;

        float halfLen = totalLength * 0.5F;
        float[] px = new float[segments + 1];
        float[] py = new float[segments + 1];
        float[] pz = new float[segments + 1];

        for (int i = 0; i <= segments; i++) {
            float t = (float) i / segments;
            float envelope = getToothpickProfile(t, tipRatio);

            px[i] = (random.nextFloat() * 2.0F - 1.0F) * maxJitter * envelope;
            py[i] = (random.nextFloat() * 2.0F - 1.0F) * maxJitter * envelope;
            pz[i] = -halfLen + (totalLength * t);
        }

        renderBoltCore(matrix, consumer, px, py, pz, segments, maxRadius * 1.9F, tipRatio, 1.0F, 0.85F, 0.12F, 0.45F);
        renderBoltCore(matrix, consumer, px, py, pz, segments, maxRadius, tipRatio, 1.0F, 0.96F, 0.82F, 0.95F);

        ProceduralLightningRenderer.renderRadialBolts(
                poseStack, buffer,
                entity.getId(), entity.tickCount,
                0.0F, 0.0F, -0.8F,
                0.0F, 0.0F, 0.8F,
                6,
                0.28F,
                4, 10,
                0.35F, 1.35F,
                7,
                0.0032F,
                0.065F,
                1.0F, 0.96F, 0.82F,
                1.0F, 0.85F, 0.12F, 0.45F
        );

        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    private float getToothpickProfile(float t, float tipRatio) {
        if (t < tipRatio) {
            return t / tipRatio;
        } else if (t > 1.0F - tipRatio) {
            return (1.0F - t) / tipRatio;
        }
        return 1.0F;
    }

    private void renderBoltCore(Matrix4f matrix, VertexConsumer consumer,
                                float[] px, float[] py, float[] pz, int segments,
                                float maxRadius, float tipRatio, float r, float g, float b, float a) {
        for (int i = 0; i < segments; i++) {
            float t0 = (float) i / segments;
            float t1 = (float) (i + 1) / segments;

            float r0 = maxRadius * getToothpickProfile(t0, tipRatio);
            float r1 = maxRadius * getToothpickProfile(t1, tipRatio);

            addQuad(matrix, consumer,
                    px[i] - r0, py[i] + r0, pz[i],
                    px[i] + r0, py[i] + r0, pz[i],
                    px[i + 1] + r1, py[i + 1] + r1, pz[i + 1],
                    px[i + 1] - r1, py[i + 1] + r1, pz[i + 1],
                    r, g, b, a);
            addQuad(matrix, consumer,
                    px[i] + r0, py[i] - r0, pz[i],
                    px[i] - r0, py[i] - r0, pz[i],
                    px[i + 1] - r1, py[i + 1] - r1, pz[i + 1],
                    px[i + 1] + r1, py[i + 1] - r1, pz[i + 1],
                    r, g, b, a);
            addQuad(matrix, consumer,
                    px[i] + r0, py[i] + r0, pz[i],
                    px[i] + r0, py[i] - r0, pz[i],
                    px[i + 1] + r1, py[i + 1] - r1, pz[i + 1],
                    px[i + 1] + r1, py[i + 1] + r1, pz[i + 1],
                    r, g, b, a);
            addQuad(matrix, consumer,
                    px[i] - r0, py[i] - r0, pz[i],
                    px[i] - r0, py[i] + r0, pz[i],
                    px[i + 1] - r1, py[i + 1] + r1, pz[i + 1],
                    px[i + 1] - r1, py[i + 1] - r1, pz[i + 1],
                    r, g, b, a);
        }
    }

    private void addQuad(Matrix4f matrix, VertexConsumer consumer,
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

    @Override
    public ResourceLocation getTextureLocation(LightningArrowEntity entity) {
        return null;
    }
}
