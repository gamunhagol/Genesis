package com.gamunhagol.genesismod.client.renderer.entity.projectile;

import com.gamunhagol.genesismod.world.entity.projectile.magic.child.DividedEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public class DividedRenderer extends EntityRenderer<DividedEntity> {

    private static final float SIN_45 = (float) Math.sin(Math.PI / 4D);

    public DividedRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(DividedEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();

        poseStack.translate(0.0D, entity.getBbHeight() * 0.5D, 0.0D);
        poseStack.scale(2.0F, 2.0F, 2.0F);

        float rotationAngle = ((float) entity.tickCount + partialTicks) * 3.0F;
        VertexConsumer consumer = buffer.getBuffer(RenderType.lightning());

        float outerHalfSize = 0.25F;
        float coreHalfSize = 0.11F;

        poseStack.mulPose(Axis.YP.rotationDegrees(rotationAngle));
        poseStack.mulPose((new Quaternionf()).setAngleAxis((float) (Math.PI / 3D), SIN_45, 0.0F, SIN_45));
        renderCube(poseStack.last().pose(), consumer, outerHalfSize, 0.14F, 0.85F, 0.35F, 0.28F);

        poseStack.scale(0.875F, 0.875F, 0.875F);
        poseStack.mulPose((new Quaternionf()).setAngleAxis((float) (Math.PI / 3D), SIN_45, 0.0F, SIN_45));
        poseStack.mulPose(Axis.YP.rotationDegrees(rotationAngle));
        renderCube(poseStack.last().pose(), consumer, outerHalfSize, 0.20F, 0.92F, 0.42F, 0.34F);

        poseStack.scale(0.875F, 0.875F, 0.875F);
        poseStack.mulPose((new Quaternionf()).setAngleAxis((float) (Math.PI / 3D), SIN_45, 0.0F, SIN_45));
        poseStack.mulPose(Axis.YP.rotationDegrees(rotationAngle));
        renderCube(poseStack.last().pose(), consumer, coreHalfSize, 0.65F, 1.0F, 0.80F, 0.85F);

        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    private void renderCube(Matrix4f matrix, VertexConsumer consumer, float s, float r, float g, float b, float a) {
        addQuad(matrix, consumer,
                -s,  s, -s,
                -s,  s,  s,
                s,  s,  s,
                s,  s, -s,
                r, g, b, a);
        addQuad(matrix, consumer,
                -s, -s,  s,
                -s, -s, -s,
                s, -s, -s,
                s, -s,  s,
                r, g, b, a);
        addQuad(matrix, consumer,
                -s, -s,  s,
                s, -s,  s,
                s,  s,  s,
                -s,  s,  s,
                r, g, b, a);
        addQuad(matrix, consumer,
                s, -s, -s,
                -s, -s, -s,
                -s,  s, -s,
                s,  s, -s,
                r, g, b, a);
        addQuad(matrix, consumer,
                s, -s,  s,
                s, -s, -s,
                s,  s, -s,
                s,  s,  s,
                r, g, b, a);
        addQuad(matrix, consumer,
                -s, -s, -s,
                -s, -s,  s,
                -s,  s,  s,
                -s,  s, -s,
                r, g, b, a);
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
    public ResourceLocation getTextureLocation(DividedEntity entity) {
        return null;
    }
}
