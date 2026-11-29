package com.gamunhagol.genesismod.events.client;

import com.gamunhagol.genesismod.main.GenesisMod;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix4f;

@Mod.EventBusSubscriber(modid = GenesisMod.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class GenesisClientRenderEvents {

    private static Vec3 activeTargetPos = null;
    private static int beamTicksRemaining = 0;
    private static final int MAX_BEAM_TICKS = 40;

    public static void spawnBeam(Vec3 targetPos) {
        activeTargetPos = targetPos;
        beamTicksRemaining = MAX_BEAM_TICKS;
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END && beamTicksRemaining > 0) {
            beamTicksRemaining--;
            if (beamTicksRemaining <= 0) {
                activeTargetPos = null;
            }
        }
    }

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES) return;
        if (activeTargetPos == null || beamTicksRemaining <= 0) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        PoseStack poseStack = event.getPoseStack();
        MultiBufferSource.BufferSource bufferSource = mc.renderBuffers().bufferSource();
        float partialTicks = event.getPartialTick();

        Vec3 cameraPos = event.getCamera().getPosition();
        Vec3 startPos = mc.player.getEyePosition(partialTicks).add(0.0D, -0.35D, 0.0D);

        double dx = activeTargetPos.x - startPos.x;
        double dy = activeTargetPos.y - startPos.y;
        double dz = activeTargetPos.z - startPos.z;
        float length = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);

        if (length < 0.1F) return;

        float progress = (beamTicksRemaining - partialTicks) / (float) MAX_BEAM_TICKS;
        float alphaFactor = Mth.clamp(progress * 2.0F, 0.0F, 1.0F);
        float pulse = 1.0F + 0.12F * Mth.sin((mc.level.getGameTime() + partialTicks) * 0.6F);

        poseStack.pushPose();
        poseStack.translate(startPos.x - cameraPos.x, startPos.y - cameraPos.y, startPos.z - cameraPos.z);

        float yaw = (float) Math.toDegrees(Math.atan2(dx, dz));
        float pitch = (float) Math.toDegrees(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));

        poseStack.mulPose(Axis.YP.rotationDegrees(yaw));
        poseStack.mulPose(Axis.XP.rotationDegrees(-pitch + 90.0F));
        poseStack.mulPose(Axis.YP.rotationDegrees((mc.level.getGameTime() + partialTicks) * 4.0F));

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.lightning());
        Matrix4f matrix = poseStack.last().pose();

        float coreStartRadius = 0.02F * pulse * alphaFactor;
        float coreEndRadius = 0.05F * pulse * alphaFactor;
        renderBeamTube(matrix, consumer, length, coreStartRadius, coreEndRadius,
                1.0F, 0.92F, 0.7F, 0.95F * alphaFactor, 0.15F * alphaFactor);

        float glowStartRadius = 0.06F * pulse * alphaFactor;
        float glowEndRadius = 0.22F * pulse * alphaFactor;
        renderBeamTube(matrix, consumer, length, glowStartRadius, glowEndRadius,
                1.0F, 0.35F, 0.0F, 0.45F * alphaFactor, 0.0F);

        poseStack.popPose();

        bufferSource.endBatch(RenderType.lightning());
    }

    private static void renderBeamTube(Matrix4f matrix, VertexConsumer consumer, float length,
                                       float rStart, float rEnd,
                                       float r, float g, float b, float alphaStart, float alphaEnd) {
        addQuad(matrix, consumer, -rStart, rStart, rStart, rStart, -rEnd, rEnd, rEnd, rEnd, length, r, g, b, alphaStart, alphaEnd);
        addQuad(matrix, consumer, rStart, -rStart, -rStart, -rStart, rEnd, -rEnd, -rEnd, -rEnd, length, r, g, b, alphaStart, alphaEnd);
        addQuad(matrix, consumer, rStart, rStart, rStart, -rStart, rEnd, rEnd, rEnd, -rEnd, length, r, g, b, alphaStart, alphaEnd);
        addQuad(matrix, consumer, -rStart, -rStart, -rStart, rStart, -rEnd, -rEnd, -rEnd, rEnd, length, r, g, b, alphaStart, alphaEnd);
    }

    private static void addQuad(Matrix4f matrix, VertexConsumer consumer,
                                float x1, float z1, float x2, float z2,
                                float x3, float z3, float x4, float z4,
                                float length, float r, float g, float b, float aStart, float aEnd) {
        consumer.vertex(matrix, x1, 0.0F, z1).color(r, g, b, aStart).endVertex();
        consumer.vertex(matrix, x2, 0.0F, z2).color(r, g, b, aStart).endVertex();
        consumer.vertex(matrix, x3, length, z3).color(r, g, b, aEnd).endVertex();
        consumer.vertex(matrix, x4, length, z4).color(r, g, b, aEnd).endVertex();
    }
}
