package net.bon.oddsnends;

import com.google.gson.*;
import com.mojang.serialization.Codec;
import net.bon.oddsnends.registries.*;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.neoforged.fml.ModList;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

import java.io.IOException;
import java.nio.file.Path;

@Mod(OddsNEnds.MOD_ID)
public class OddsNEnds {
    public static BlockPos lastKnownPortalPos;
    public static final String MOD_ID = "oddsnends";
    public static final Logger LOGGER = LogUtils.getLogger();

    public OddsNEnds(IEventBus bus, ModContainer container) {
        bus.addListener(this::commonSetup);

        OddItems.ITEM.register(bus);
        OddBlocks.init(bus);
        OddCompat.init();
        OddTab.CREATIVE_MODE_TAB.register(bus);
        OddBlockEntityTypes.init(bus);
        OddParticleTypes.init(bus);
        OddStructProcessors.init(bus);


        NeoForge.EVENT_BUS.register(this);

        bus.addListener(this::addCreative);

        container.registerConfig(ModConfig.Type.COMMON, OddConfig.SPEC);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

        LOGGER.info("HELLO FROM COMMON SETUP");

        LOGGER.info("{}{}", OddConfig.MAGIC_NUMBER_INTRODUCTION.get(), OddConfig.MAGIC_NUMBER.getAsInt());

        OddConfig.ITEM_STRINGS.get().forEach((item) -> LOGGER.info("ITEM >> {}", item));
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("Odds N' Ends? guh??");
    }
}
