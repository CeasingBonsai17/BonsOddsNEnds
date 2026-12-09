package net.bon.oddsnends.event;

import net.bon.oddsnends.OddsNEnds;
import net.bon.oddsnends.compat.OddBuiltinPacks;
import net.bon.oddsnends.registries.OddCompat;
import net.bon.oddsnends.resourcykeys.OddUtil;
import net.bon.oddsnends.type.entities.renderer.OddRenderTypes;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderFrameEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

@SuppressWarnings("unused")
@EventBusSubscriber(modid = OddsNEnds.MOD_ID)
public class OddEvents {

//    @SubscribeEvent
//    public static void onCameraSetup(ViewportEvent.ComputeCameraAngles event) {
//        OddRenderTypes.updateCameraPos(Minecraft.getInstance().gameRenderer.getMainCamera().getPosition());
//    }
//
//    @SubscribeEvent
//    public static void onRenderTick(RenderLevelStageEvent event) {
//        if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_LEVEL) {
//            OddRenderTypes.updateLayerOffset();
//        }
//    }

    @SubscribeEvent
    private static void addBuiltInPacks(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.SERVER_DATA) {
            if (ModList.get().isLoaded("farmersdelight")) OddBuiltinPacks.dpFDCompat(event);
            if (ModList.get().isLoaded("neapolitan")) OddBuiltinPacks.dpNeapolitanCompat(event);
            if (ModList.get().isLoaded("bountifulfares")) OddBuiltinPacks.dpBFCompat(event);
        }
    }

    public static void blockInteractions(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        int number = level.random.nextIntBetweenInclusive(0, 9);

        if (level.getBlockState(event.getPos()).getBlock() instanceof BedBlock && level.dimension() == OddUtil.CATACOMBS) {


            if (level.dimension() == OddUtil.CATACOMBS) {
                event.getEntity().displayClientMessage(Component.translatable("block.oddsnends.bed.no_sleep", Component.translatable("block.oddsnends.bed.catacombs_" + number)), true);
                event.setCancellationResult(InteractionResult.SUCCESS);
            }
        }
    }

    @SubscribeEvent
    public static void buildCreativeTabContents(BuildCreativeModeTabContentsEvent event) {
        OddCompat.addCompatToTab(event);
    }
}
