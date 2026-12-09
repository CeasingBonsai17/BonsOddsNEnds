package net.bon.oddsnends.registries;

import net.bon.oddsnends.OddsNEnds;
import net.bon.oddsnends.temp_util.WoodRegisterer;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

public class OddTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, OddsNEnds.MOD_ID);


    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ODDSNENDS = CREATIVE_MODE_TAB.register("oddsnends", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.oddsnends"))
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> OddItems.CIDERINE.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(OddItems.DUNGEON_GUIDEBOOK);

                output.accept(OddItems.CIDERINE);
                output.accept(OddItems.CARAMELIZED_CIDERINE.get());
                output.accept(OddBlocks.CIDERINE_LOG);
                output.accept(OddBlocks.STRIPPED_CIDERINE_LOG);
                output.accept(OddBlocks.CIDERINE_WOOD);
                output.accept(OddBlocks.STRIPPED_CIDERINE_WOOD);
                output.accept(OddBlocks.CIDERINE_PLANKS);

                new WoodRegisterer.TabUtils(OddsNEnds.MOD_ID, "ciderine", List.of(OddBlocks.CIDERINE_LEAVES, OddBlocks.FLOWERING_CIDERINE_LEAVES, OddBlocks.CIDERINE_SAPLING)).tabItems(output);

                output.accept(OddBlocks.FLAX_FLOWERS.get());
                output.accept(OddBlocks.DRIED_FLAX_FLOWERS.get());
                output.accept(OddItems.FLAX_SEEDS.get());
                output.accept(OddItems.FLAX_FIBERS.get());
                output.accept(OddBlocks.FLAX_BALE.get());
                output.accept(OddItems.LINEN_PATCH.get());
                output.accept(OddBlocks.LINEN_BLOCK.get());
                output.accept(OddBlocks.LINEN_CARPET.get());

                output.accept(OddBlocks.SPINEROOT.get());
                output.accept(OddBlocks.FIELD_CLOVERS.get());
                output.accept(OddBlocks.RUSTY_CLOVERS.get());

                output.accept(OddBlocks.WILD_LACO.get());
                output.accept(OddItems.LACO_BEANS.get());
                output.accept(OddItems.LACO_BAR.get());
                output.accept(OddBlocks.LACO_TILES.get());
                output.accept(OddBlocks.LACO_TILE_STAIRS.get());
                output.accept(OddBlocks.LACO_TILE_SLAB.get());

                output.accept(OddBlocks.CAVE_BRANCHES.get());

                output.accept(OddBlocks.GIANT_PADMA.get());

                output.accept(OddBlocks.SHEARED_GIANT_PADMA.get());
                output.accept(OddItems.GIANT_PADMA_PETAL.get());

                output.accept(OddItems.MANDRAKE_SEEDS.get());
                output.accept(OddItems.MANDRAKE.get());
                output.accept(OddItems.PEELED_MANDRAKE.get());
                output.accept(OddItems.LACO_COVERED_MANDRAKE.get());

                output.accept(OddItems.ALGAE.get());

                output.accept(OddBlocks.WILD_ANTHESI.get());
                output.accept(OddItems.ANTHESI_PIT.get());
                output.accept(OddItems.ANTHESI_FRUIT.get());
                output.accept(OddItems.ANTHESI_FRUIT_HALF.get());
                output.accept(OddBlocks.ANTHESI_CAKE.get());

                output.accept(OddBlocks.GLIMMOLD_BULB);
                output.accept(OddBlocks.MANASTONE);
                output.accept(OddBlocks.MANASTONE_STAIRS);
                output.accept(OddBlocks.MANASTONE_SLAB);
                output.accept(OddBlocks.MANASTONE_BRICKS);
                output.accept(OddBlocks.MANASTONE_BRICK_STAIRS);
                output.accept(OddBlocks.MANASTONE_BRICK_SLAB);
                output.accept(OddBlocks.MANASTONE_BRICK_WALL);
                output.accept(OddBlocks.SMALL_MANASTONE_BRICKS);
                output.accept(OddBlocks.SMALL_MANASTONE_BRICK_STAIRS);
                output.accept(OddBlocks.SMALL_MANASTONE_BRICK_SLAB);
                output.accept(OddBlocks.SMALL_MANASTONE_BRICK_WALL);
                output.accept(OddBlocks.MANASTONE_TILES);
                output.accept(OddBlocks.MANASTONE_MOSAIC);
                output.accept(OddBlocks.MANASTONE_PILLAR);
                output.accept(OddBlocks.SMOOTH_MANASTONE);
                output.accept(OddBlocks.SMOOTH_MANASTONE_SLAB);
                output.accept(OddItems.MANASTONE_TABLET);

                output.accept(OddBlocks.SHALE.get());
                output.accept(OddBlocks.SHALE_BRICKS.get());
                output.accept(OddBlocks.SHALE_BRICK_STAIRS.get());
                output.accept(OddBlocks.SHALE_BRICK_SLAB.get());
                output.accept(OddBlocks.CHISELED_SHALE_PILLAR.get());
                output.accept(OddBlocks.SHALE_PILLAR.get());
                output.accept(OddBlocks.POLISHED_SHALE.get());
                output.accept(OddBlocks.POLISHED_SHALE_STAIRS.get());
                output.accept(OddBlocks.POLISHED_SHALE_SLAB.get());
                output.accept(OddBlocks.QUARTZ_SAND.get());
                output.accept(OddBlocks.ROUGH_QUARTZ.get());
                output.accept(OddBlocks.ROUGH_QUARTZ_STAIRS.get());
                output.accept(OddBlocks.ROUGH_QUARTZ_SLAB.get());
                output.accept(OddBlocks.SUSPICIOUS_QUARTZ_SAND.get());
                output.accept(OddBlocks.QUARTZ_GLASS.get());
                output.accept(OddBlocks.QUARTZ_GLASS_PANE.get());
                output.accept(Items.GRAVEL);
                output.accept(OddBlocks.SHORESTONE.get());
                output.accept(OddBlocks.SHORESTONE_BRICKS.get());
                output.accept(OddBlocks.SHORESTONE_BRICK_STAIRS.get());
                output.accept(OddBlocks.SHORESTONE_BRICK_SLAB.get());
                output.accept(Items.SUSPICIOUS_GRAVEL);
                output.accept(OddBlocks.RUSTY_BASALT.get());
                output.accept(OddBlocks.POLISHED_RUSTY_BASALT.get());
                output.accept(OddBlocks.SMOOTH_RUSTY_BASALT.get());
            }).build());
}
