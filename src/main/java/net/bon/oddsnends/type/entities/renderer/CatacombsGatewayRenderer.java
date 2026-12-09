package net.bon.oddsnends.type.entities.renderer;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import com.mojang.math.Axis;
import net.bon.oddsnends.OddsNEnds;
import net.bon.oddsnends.type.entities.block.CatacombsGatewayBlockEntity;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
public class CatacombsGatewayRenderer<T extends CatacombsGatewayBlockEntity> implements BlockEntityRenderer<T> {
    public static final ResourceLocation END_PORTAL_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/end_portal.png");
    private static final ResourceLocation UP = OddsNEnds.id("textures/block/manastone.png");
    private static final ResourceLocation MID = OddsNEnds.id("textures/block/manastone_bricks.png");

    public CatacombsGatewayRenderer(BlockEntityRendererProvider.Context ctx) {
    }

    public void render(@NotNull T entity, float partialTick, PoseStack pose, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        Matrix4f mat = new PoseStack().last().pose();
        //VertexConsumer roomBuffer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        //renderRoom(pose, roomBuffer, mat);

        renderCube(entity, mat, bufferSource, 0, 0);
    }

    public void renderCube(T entity, Matrix4f mat, MultiBufferSource bufferSource, float offsetUp, float offsetDown) {
        VertexConsumer buffer = bufferSource.getBuffer(OddRenderTypes.catacombsGateway());
        renderFace(entity, mat, buffer, 1.0F, 0.0F, 1.0F, 1.0F, offsetUp, offsetUp, offsetDown, offsetDown, Direction.SOUTH);
        renderFace(entity, mat, buffer, 0.0F, 1.0F, 0.0F, 0.0F, offsetUp, offsetUp, offsetDown, offsetDown, Direction.NORTH);
        renderFace(entity, mat, buffer, 1.0F, 1.0F, 0.0F, 1.0F, offsetDown, offsetUp, offsetUp, offsetDown, Direction.EAST);
        renderFace(entity, mat, buffer, 0.0F, 0.0F, 1.0F, 0.0F, offsetDown, offsetUp, offsetUp, offsetDown, Direction.WEST);
        renderFace(entity, mat, buffer, 0.0F, 1.0F, 0.0F, 1.0F, offsetDown, offsetDown, offsetDown, offsetDown, Direction.DOWN);
        renderFace(entity, mat, buffer, 0.0F, 1.0F, 1.0F, 0.0F, offsetUp, offsetUp, offsetUp, offsetUp, Direction.UP);
    }

    private void renderFace(T entity, Matrix4f mat, VertexConsumer buffer, float x1, float x2, float z1, float z2, float y1, float y2, float y3, float y4, Direction dir) {
        //if (entity.shouldRenderFace(dir, entity)) {
        BlockPos blockPos = entity.getBlockPos();
        buffer.addVertex(mat, x1, y1, z1).setUv(0.0f, y1 - 0.5f);
        buffer.addVertex(mat, x2, y2, z1).setUv(0.0f, y2 - 0.5f);
        buffer.addVertex(mat, x2, y3, z2).setUv(0.0f, y3 - 0.5f);
        buffer.addVertex(mat, x1, y4, z2).setUv(0.0f, y4 - 0.5f);
        //}
    }

    protected float offset(Direction direction) {
        return direction.getAxisDirection() == Direction.AxisDirection.POSITIVE ? 0.75F : 0.25F;
    }

    private void renderRoom(PoseStack pose, MultiBufferSource bufferSource, Matrix4f mat) {

        VertexConsumer buffer = bufferSource.getBuffer(RenderType.waterMask());
        RenderSystem.setShader(GameRenderer::getPositionTexShader);

        for (int i = 0; i < 5; ++i) {
            if (i == 0) {
                RenderSystem.setShaderTexture(0, MID);
                pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90.0F));
            }
            if (i == 1) {
                RenderSystem.setShaderTexture(0, MID);
                pose.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(180.0F));
                pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(-90.0F));
            }
            if (i == 2) {
                RenderSystem.setShaderTexture(0, UP);
                pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(180.0F));
            }
            if (i == 3) {
                RenderSystem.setShaderTexture(0, MID);
                pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90.0F));
                pose.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(90.0F));
            }
            if (i == 4) {
                RenderSystem.setShaderTexture(0, MID);
                pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90.0F));
                pose.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(-90.0F));
            }

            buffer.addVertex(mat, -10.0F, -10.0F, -10.0F).setUv(0.0F, 0.0F);
            buffer.addVertex(mat, -10.0F, -10.0F, 10.0F).setUv(0.0F, 1.0F);
            buffer.addVertex(mat, 10.0F, -10.0F, 10.0F).setUv(1.0F, 1.0F);
            buffer.addVertex(mat, 10.0F, -10.0F, -10.0F).setUv(1.0F, 0.0F);
        }
    }
}