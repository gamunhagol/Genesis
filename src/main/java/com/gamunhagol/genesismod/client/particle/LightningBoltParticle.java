package com.gamunhagol.genesismod.client.particle;

import com.gamunhagol.genesismod.client.renderer.util.util.ProceduralLightningRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class LightningBoltParticle extends Particle {
    private final float scale;
    private final long baseSeed;
    private final float coreR, coreG, coreB;
    private final float glowR, glowG, glowB;

    protected LightningBoltParticle(ClientLevel level, double x, double y, double z, LightningBoltParticleOptions options) {
        super(level, x, y, z);
        this.scale = options.scale() > 0.0F ? options.scale() : 1.0F;
        this.lifetime = options.lifetime() > 0 ? options.lifetime() : 8;
        this.baseSeed = level.random.nextLong();
        this.gravity = 0.0F;
        this.hasPhysics = false;

        this.coreR = options.coreColor().x;
        this.coreG = options.coreColor().y;
        this.coreB = options.coreColor().z;
        this.glowR = options.glowColor().x;
        this.glowG = options.glowColor().y;
        this.glowB = options.glowColor().z;
    }

    @Override
    public void render(VertexConsumer buffer, Camera camera, float partialTicks) {
        Vec3 camPos = camera.getPosition();
        float px = (float) (Mth.lerp(partialTicks, this.xo, this.x) - camPos.x);
        float py = (float) (Mth.lerp(partialTicks, this.yo, this.y) - camPos.y);
        float pz = (float) (Mth.lerp(partialTicks, this.zo, this.z) - camPos.z);

        PoseStack poseStack = new PoseStack();
        poseStack.pushPose();
        poseStack.translate(px, py, pz);

        MultiBufferSource.BufferSource bufferSource = Minecraft.getInstance().renderBuffers().bufferSource();
        float progress = Mth.clamp((this.age + partialTicks) / (float) this.lifetime, 0.0F, 1.0F);
        long seed = this.baseSeed + (this.age / 2);

        int minBolts = this.scale < 0.7F ? 4 : 7;
        int maxBolts = this.scale < 0.7F ? 7 : 11;

        ProceduralLightningRenderer.renderBurstBolts(
                poseStack, bufferSource,
                seed, progress,
                minBolts, maxBolts,
                0.9F * this.scale, 1.85F * this.scale,
                this.scale < 0.7F ? 6 : 8,
                0.011F * this.scale,
                0.11F * this.scale,
                this.coreR, this.coreG, this.coreB,
                this.glowR, this.glowG, this.glowB,
                this.scale < 0.7F ? 0.45F : 0.55F
        );

        bufferSource.endBatch();
        poseStack.popPose();
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.CUSTOM;
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<LightningBoltParticleOptions> {
        @Override
        public Particle createParticle(LightningBoltParticleOptions options, ClientLevel level,
                                       double x, double y, double z,
                                       double xSpeed, double ySpeed, double zSpeed) {
            return new LightningBoltParticle(level, x, y, z, options);
        }
    }
}
