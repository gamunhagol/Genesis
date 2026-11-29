package com.gamunhagol.genesismod.client.renderer.entity.projectile;

import com.gamunhagol.genesismod.client.renderer.util.util.ProceduralLightningRenderer;
import com.gamunhagol.genesismod.world.entity.projectile.magic.child.DimensionalStarEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

public class DimensionalStarRenderer extends EntityRenderer<DimensionalStarEntity> {

    public DimensionalStarRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(DimensionalStarEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        int lifeTicks = entity.getLifeTicks();
        if (lifeTicks >= 300) {
            poseStack.pushPose();
            poseStack.translate(0.0D, entity.getBbHeight() * 0.5D + 0.1D, 0.0D);

            float instability = Mth.clamp((lifeTicks - 300) / 300.0F, 0.0F, 1.0F);
            float spawnChance = 0.18F + (instability * 0.30F);

            RandomSource colorRand = RandomSource.create((long) entity.getId() * 131L + (entity.tickCount / 4));
            float blend = colorRand.nextFloat();

            float coreR = Mth.lerp(blend, 0.80F, 0.94F);
            float coreG = Mth.lerp(blend, 0.92F, 0.82F);
            float coreB = 1.0F;

            float glowR = Mth.lerp(blend, 0.22F, 0.68F);
            float glowG = Mth.lerp(blend, 0.52F, 0.18F);
            float glowB = 1.0F;

            ProceduralLightningRenderer.renderRadialBolts(
                    poseStack, buffer,
                    entity.getId(), entity.tickCount,
                    7,
                    spawnChance,
                    3, 8,
                    0.8F, 2.5F,
                    8,
                    0.005F,
                    0.095F,
                    coreR, coreG, coreB,
                    glowR, glowG, glowB, 0.55F
            );

            poseStack.popPose();
        }

        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(DimensionalStarEntity entity) {
        return null;
    }
}
