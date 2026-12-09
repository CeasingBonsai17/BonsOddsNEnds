package net.bon.oddsnends.type.entities.renderer;


import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.bon.oddsnends.registries.OddShaders;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.blockentity.TheEndPortalRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import team.lodestar.lodestone.registry.client.LodestoneRenderTypes;
import team.lodestar.lodestone.systems.rendering.LodestoneRenderType;
import team.lodestar.lodestone.systems.rendering.rendeertype.RenderTypeProvider;
import team.lodestar.lodestone.systems.rendering.rendeertype.RenderTypeToken;

import static net.minecraft.client.renderer.RenderStateShard.RENDERTYPE_LIGHTNING_SHADER;
import static team.lodestar.lodestone.registry.client.LodestoneRenderTypes.createGenericRenderType;

public class OddRenderTypes {
    public static final ResourceLocation END_SKY_LOCATION = ResourceLocation.withDefaultNamespace("textures/block/shroomlight.png");
    public static final ResourceLocation END_PORTAL_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/end_portal.png");


    public static final RenderTypeProvider CATACOMBS_GATEWAY = new RenderTypeProvider(token ->
            createGenericRenderType(token, "lightning", DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS, LodestoneRenderTypes.builder()
                    .setShaderState(RENDERTYPE_LIGHTNING_SHADER)
                    .setTextureState(RenderStateShard.MultiTextureStateShard.builder().add(END_SKY_LOCATION, false, false).add(END_PORTAL_LOCATION, false, false).build())
                    .setLightmapState(RenderType.LIGHTMAP)
            ));

    public static final RenderTypeProvider OLD_CATACOMBS_GATEWAY = new RenderTypeProvider(token ->
            createGenericRenderType(token, "catacombs_gateway", DefaultVertexFormat.POSITION_TEX, VertexFormat.Mode.QUADS, LodestoneRenderTypes.builder()
                    .setShaderState(new RenderStateShard.ShaderStateShard(OddRenderTypes::getCatacombsGatewayShader))
                    .setTextureState(
                            RenderStateShard.MultiTextureStateShard.builder()
                                    .add(TheEndPortalRenderer.END_SKY_LOCATION, false, false)
                                    .add(TheEndPortalRenderer.END_PORTAL_LOCATION, false, false)
                                    .build()
                    )
            ));

    public static ShaderInstance getCatacombsGatewayShader() {
        return OddShaders.CATACOMBS_ENTRANCE.getShaderInstance();
    }

    public static LodestoneRenderType catacombsGateway() {
        return OLD_CATACOMBS_GATEWAY.apply(RenderTypeToken.createToken(END_SKY_LOCATION)).getRenderType();
    }

    public static void updateCameraPos(Vec3 position) {
        if (getCatacombsGatewayShader() != null) getCatacombsGatewayShader().safeGetUniform("CameraPos").set((float) position.x, (float) position.y, (float) position.z);
    }

    public static void updateLayerOffset() {
        if (getCatacombsGatewayShader() != null) getCatacombsGatewayShader().safeGetUniform("LayerOffset").set(System.currentTimeMillis() % 700000L / 700000.0F);
    }
}