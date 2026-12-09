package net.bon.oddsnends.registries;

import com.google.common.collect.Sets;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.preprocessor.GlslPreprocessor;
import com.mojang.blaze3d.shaders.Program;
import com.mojang.blaze3d.shaders.ProgramManager;
import com.mojang.blaze3d.shaders.Uniform;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.bon.oddsnends.OddsNEnds;
import net.minecraft.FileUtil;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceProvider;
import org.apache.commons.io.IOUtils;
import team.lodestar.lodestone.systems.rendering.shader.LodestoneShaderRegistry;
import team.lodestar.lodestone.systems.rendering.shader.ShaderHolder;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.util.Set;

public class OddShaders {
    public static final LodestoneShaderRegistry SHADER = new LodestoneShaderRegistry(OddsNEnds.MOD_ID);

    public static final ShaderHolder CATACOMBS_ENTRANCE = SHADER.register(new ShaderHolder(OddsNEnds.id("catacombs_gateway"), DefaultVertexFormat.POSITION_TEX));
}