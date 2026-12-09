package net.bon.oddsnends;

import net.bon.oddsnends.registries.OddBlockEntityTypes;
import net.bon.oddsnends.registries.OddParticleTypes;
import net.bon.oddsnends.type.entities.renderer.CatacombsGatewayRenderer;
import net.bon.oddsnends.type.entities.renderer.TrapSpawnerRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.util.TriState;
import team.lodestar.lodestone.systems.particle.world.LodestoneWorldParticle;
import team.lodestar.lodestone.systems.particle.world.type.LodestoneWorldParticleType;

@Mod(value = OddsNEnds.MOD_ID, dist = Dist.CLIENT)
public class OddsNEndsClient {
    public static TriState gatewayFlag;
    public OddsNEndsClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    public static void registerRenderers() {
        BlockEntityRenderers.register(OddBlockEntityTypes.CATACOMBS_GATEWAY.get(), CatacombsGatewayRenderer::new);
        //BlockEntityRenderers.register(OddBlockEntityTypes.TRAP_SPAWNER.get(), TrapSpawnerRenderer::new);
    }

    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(OddParticleTypes.CATACOMBS_MIST.get(), LodestoneWorldParticleType.Factory::new);
    }
}