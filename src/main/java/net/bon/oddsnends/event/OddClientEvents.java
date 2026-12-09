package net.bon.oddsnends.event;

import net.bon.oddsnends.OddsNEnds;
import net.bon.oddsnends.OddsNEndsClient;
import net.bon.oddsnends.registries.OddBlocks;
import net.bon.oddsnends.registries.OddParticleTypes;
import net.jadenxgamer.elysium_api.impl.client.assetdriven.fog_settings.FogSettingsManager;
import net.jadenxgamer.elysium_api.impl.client.assetdriven.lightmap_settings.LightmapSettingsManager;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.common.util.TriState;
import team.lodestar.lodestone.systems.particle.world.type.LodestoneWorldParticleType;

@SuppressWarnings("unused")
@EventBusSubscriber(modid = OddsNEnds.MOD_ID, value = Dist.CLIENT)
public class OddClientEvents {

    @SubscribeEvent
    public static void onClientTickPost(ClientTickEvent.Post event) {
        if(OddsNEndsClient.gatewayFlag != null) {
            if (OddsNEndsClient.gatewayFlag.isTrue()) FogSettingsManager.enableEventFlag(OddsNEnds.id("gateway_flag"));
            if (!OddsNEndsClient.gatewayFlag.isTrue()) FogSettingsManager.disableEventFlag(OddsNEnds.id("gateway_flag"));
        }
    }

    @SubscribeEvent
    public static void onClientTickPre(ClientTickEvent.Pre event) {
        if(Minecraft.getInstance().player != null)
            if(!(Minecraft.getInstance().player.getInBlockState().getBlock() == OddBlocks.CATACOMBS_GATEWAY.get())) {
                OddsNEndsClient.gatewayFlag = TriState.FALSE;
            }
    }

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        OddsNEndsClient.registerParticles(event);
    }


    //@SubscribeEvent
    //public static void onClientSetup(FMLClientSetupEvent event) {
    //    OddsNEndsClient.registerRenderers();
    //}

    //@SubscribeEvent
    //public static void registerShaders(RegisterShadersEvent event) {
    //    OddShaders.SHADER.init(event);
    //}
}
