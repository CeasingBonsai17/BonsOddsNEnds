package net.bon.oddsnends.registries;

import net.bon.oddsnends.OddsNEnds;
import net.bon.oddsnends.temp_util.WoodRegisterer;
import net.bon.oddsnends.type.blocks.*;
import net.bon.oddsnends.type.blocksets.*;
import net.bon.oddsnends.type.growers.OddTreeGrowers;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

@SuppressWarnings({"unused", "deprecation"})

public class OddBlocks {
    public static final DeferredRegister.Blocks BLOCK = DeferredRegister.createBlocks(OddsNEnds.MOD_ID);


    public static final DeferredBlock<Block> GLIMMOLD_BULB = register("glimmold_bulb", () ->
            new GlimMoldBulbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LILY_PAD).instabreak().noCollission().noOcclusion().pushReaction(PushReaction.DESTROY).lightLevel((state) -> 8)));

    public static final DeferredBlock<Block> ANTHESI_CROP = register("anthesi_crop", () ->
            new AnthesiCropBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> WILD_ANTHESI = register("wild_anthesi", () ->
            new WildAnthesiBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> ANTHESI_CAKE = register("anthesi_cake", () ->
            new AnthesiCakeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE)));

    public static final DeferredBlock<Block> FLAX_FLOWERS = register("flax_flowers", () ->
            new FlaxFlowerBlock(MobEffects.DAMAGE_BOOST, 7, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY), false));
    public static final DeferredBlock<Block> POTTED_FLAX = BLOCK.register("potted_flax", () ->
            new FlowerPotBlock(FLAX_FLOWERS.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> DRIED_FLAX_FLOWERS = register("dried_flax_flowers", () ->
            new FlaxFlowerBlock(MobEffects.DAMAGE_BOOST, 7, BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).noCollission().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).ignitedByLava().pushReaction(PushReaction.DESTROY), true));
    public static final DeferredBlock<Block> POTTED_DRIED_FLAX = BLOCK.register("potted_dried_flax", () ->
            new FlowerPotBlock(DRIED_FLAX_FLOWERS.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> FLAX_CROP = BLOCK.register("flax_crop", () ->
            new FlaxCropBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().randomTicks().sound(SoundType.CROP).ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> FLAX_BALE = register("flax_bale", () ->
            new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.HAY_BLOCK).mapColor(MapColor.WOOD)));
    public static final DeferredBlock<Block> LINEN_BLOCK = register("linen_block", () ->
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL).mapColor(MapColor.TERRACOTTA_WHITE).strength(0.1F).randomTicks().sound(SoundType.WOOL).ignitedByLava()));
    public static final DeferredBlock<Block> LINEN_CARPET = register("linen_carpet", () ->
            new CarpetBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_CARPET).mapColor(MapColor.TERRACOTTA_WHITE).strength(0.1F).randomTicks().sound(SoundType.WOOL).ignitedByLava()));

    public static final DeferredBlock<Block> SPINEROOT = register("spineroot", () ->
            new SpinerootBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).noCollission().instabreak().randomTicks().sound(SoundType.CROP).ignitedByLava().pushReaction(PushReaction.DESTROY)));
    //public static final DeferredBlock<Block> CLOVER_GRASS_BLOCK = register("clover_grass_block", () ->
    //       new GrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FIELD_CLOVERS = register("field_clovers", () ->
            new CloverBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().sound(SoundType.CROP).ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> RUSTY_CLOVERS = register("rusty_clovers", () ->
            new CloverBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_RED).noCollission().instabreak().sound(SoundType.CROP).ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> WILD_LACO = register("wild_laco", () ->
            new WildLacoBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT).mapColor(MapColor.TERRACOTTA_WHITE)));
    public static final DeferredBlock<Block> LACO_CROP = BLOCK.register("laco_crop", () ->
            new LacoCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT).mapColor(MapColor.TERRACOTTA_WHITE)));
    public static final DeferredBlock<Block> LACO_TILES = register("laco_tiles", () ->
            new Block(BlockBehaviour.Properties.of().strength(0.5f).mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.BAMBOO)));
    public static final DeferredBlock<Block> LACO_TILE_STAIRS = register("laco_tile_stairs", () ->
            new StairBlock(LACO_TILES.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(0.5f).sound(SoundType.BAMBOO)));
    public static final DeferredBlock<Block> LACO_TILE_SLAB = register("laco_tile_slab", () ->
            new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(0.5f).sound(SoundType.BAMBOO)));

    public static final DeferredBlock<Block> ALGAE = BLOCK.register("algae", () ->
            new DirectionalPlantBlock(5, 2, BlockBehaviour.Properties.ofFullCopy(Blocks.LILY_PAD).instabreak().noCollission().noOcclusion().replaceable().pushReaction(PushReaction.DESTROY), true));
    public static final DeferredBlock<Block> CAVE_BRANCHES = register("cave_branches", () ->
            new CaveBranchBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.VINE).noOcclusion()));
    public static final DeferredBlock<Block> GIANT_PADMA = register("giant_padma", () ->
            new GiantPadmaBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_MUSHROOM_BLOCK).noOcclusion(), false));
    public static final DeferredBlock<Block> SHEARED_GIANT_PADMA = register("sheared_giant_padma", () ->
            new GiantPadmaBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_MUSHROOM_BLOCK).noOcclusion(), true));
    public static final DeferredBlock<Block> MANDRAKE_CROP = BLOCK.register("mandrake_crop", () ->
            new MandrakeCropBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().randomTicks().sound(SoundType.CROP).ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> MANDRAKE = BLOCK.register("mandrake", () ->
            new MandrakeBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().instabreak().randomTicks().sound(SoundType.CROP).ignitedByLava().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<Block> POTTED_MANDRAKE = BLOCK.register("potted_mandrake", () ->
            new FlowerPotBlock(MANDRAKE.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));


    public static final DeferredBlock<Block> CIDERINE_BLOSSOM = BLOCK.register("ciderine_blossom", () ->
            new CiderineBlossomBlock(BlockBehaviour.Properties.of().noCollission().noOcclusion().instabreak().dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY).sound(SoundType.AZALEA_LEAVES)));
    public static final DeferredBlock<Block> CIDERINE_CROP = BLOCK.register("ciderine_crop", () ->
            new CiderineCropBlock(BlockBehaviour.Properties.of().noOcclusion().pushReaction(PushReaction.DESTROY).dynamicShape().offsetType(BlockBehaviour.OffsetType.XZ).strength(0.3F).sound(SoundType.NETHER_SPROUTS)));
    public static final DeferredBlock<Block> CIDERINE = BLOCK.register("ciderine", () ->
            new HangingCiderineBlock(BlockBehaviour.Properties.of().pushReaction(PushReaction.DESTROY).noOcclusion().strength(0.3F).sound(SoundType.NETHER_SPROUTS)));
    public static final DeferredBlock<Block> CIDERINE_LOG = register("ciderine_log", () ->
            new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor((state) -> state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? MapColor.RAW_IRON : MapColor.COLOR_GRAY)));
    public static final DeferredBlock<Block> STRIPPED_CIDERINE_LOG = register("stripped_ciderine_log", () ->
            new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG).mapColor(MapColor.RAW_IRON)));
    public static final DeferredBlock<Block> CIDERINE_WOOD = register("ciderine_wood", () ->
            new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).mapColor(MapColor.COLOR_GRAY)));
    public static final DeferredBlock<Block> STRIPPED_CIDERINE_WOOD = register("stripped_ciderine_wood", () ->
            new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD).mapColor(MapColor.RAW_IRON)));
    public static final DeferredBlock<Block> CIDERINE_PLANKS = register("ciderine_planks", () ->
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(MapColor.RAW_IRON)));

    public static WoodRegisterer.Registry CIDERINE_BLOCKS = // HELLO from bon's wood gen trial and error lol
            new WoodRegisterer.Builder().namespace(OddsNEnds.MOD_ID).prefix("ciderine").mapColor(MapColor.RAW_IRON).autoBaseState().blockSetType(OddBlockSetType.CIDERINE).woodType(OddBlockTypes.CIDERINE).deferredRegistries(OddBlocks.BLOCK, OddItems.ITEM).build();

    public static final DeferredBlock<Block> CIDERINE_LEAVES = register("ciderine_leaves", () ->
            new CiderineLeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).sound(SoundType.AZALEA_LEAVES)));
    public static final DeferredBlock<Block> FLOWERING_CIDERINE_LEAVES = register("flowering_ciderine_leaves", () ->
            new CiderineLeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).sound(SoundType.AZALEA_LEAVES)));
    public static final DeferredBlock<Block> CIDERINE_SAPLING = register("ciderine_sapling", () ->
            new SaplingBlock(OddTreeGrowers.CIDERINE, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));
    public static final DeferredBlock<Block> POTTED_CIDERINE_SAPLING = BLOCK.register("potted_ciderine_sapling", () ->
            new FlowerPotBlock(CIDERINE_SAPLING.get(), BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> MANASTONE = register("manastone", () ->
        new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)));
    public static final DeferredBlock<Block> MANASTONE_SLAB = register("manastone_slab", () ->
            new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_SLAB)));
    public static final DeferredBlock<Block> MANASTONE_STAIRS = register("manastone_stairs", () ->
            new StairBlock(MANASTONE.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_SLAB)));
    public static final DeferredBlock<Block> MANASTONE_BRICKS = register("manastone_bricks", () ->
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS)));
    public static final DeferredBlock<Block> MANASTONE_BRICK_SLAB = register("manastone_brick_slab", () ->
            new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_SLAB)));
    public static final DeferredBlock<Block> MANASTONE_BRICK_STAIRS = register("manastone_brick_stairs", () ->
            new StairBlock(MANASTONE_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_STAIRS)));
    public static final DeferredBlock<Block> MANASTONE_BRICK_WALL = register("manastone_brick_wall", () ->
            new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL)));
    public static DeferredBlock<Block> SMALL_MANASTONE_BRICKS = register("small_manastone_bricks", () ->
            new SmallManastoneBricksBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS)));
    public static final DeferredBlock<Block> SMALL_MANASTONE_BRICK_SLAB = register("small_manastone_brick_slab", () ->
            new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_SLAB)));
    public static final DeferredBlock<Block> SMALL_MANASTONE_BRICK_STAIRS = register("small_manastone_brick_stairs", () ->
            new StairBlock(SMALL_MANASTONE_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_STAIRS)));
    public static final DeferredBlock<Block> SMALL_MANASTONE_BRICK_WALL = register("small_manastone_brick_wall", () ->
            new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_WALL)));
    public static final DeferredBlock<Block> MANASTONE_TILES = register("manastone_tiles", () ->
            new ManastoneTilesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)));
    public static final DeferredBlock<Block> MANASTONE_MOSAIC = register("manastone_mosaic", () ->
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)));
    public static final DeferredBlock<Block> MISTY_SMOOTH_MANASTONE = register("misty_smooth_manastone", () ->
            new MistySmoothManastoneBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_STONE)));
    public static final DeferredBlock<Block> SMOOTH_MANASTONE = register("smooth_manastone", () ->
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_STONE)));
    public static final DeferredBlock<Block> SMOOTH_MANASTONE_SLAB = register("smooth_manastone_slab", () ->
            new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_STONE_SLAB)));
    public static final DeferredBlock<Block> MANASTONE_PILLAR = register("manastone_pillar", () ->
            new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)));
    public static final DeferredBlock<Block> MANASTONE_TABLET = BLOCK.register("manastone_tablet", () ->
            new WallSignBlock(OddBlockTypes.MANASTONE, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)));

    public static final DeferredBlock<Block> SHALE = register("shale", () ->
            new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE).sound(SoundType.DEEPSLATE_BRICKS)));
    public static final DeferredBlock<Block> POLISHED_SHALE = register("polished_shale", () ->
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE).sound(SoundType.DEEPSLATE_BRICKS)));
    public static final DeferredBlock<Block> POLISHED_SHALE_STAIRS = register("polished_shale_stairs", () ->
            new StairBlock(POLISHED_SHALE.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_STAIRS).sound(SoundType.DEEPSLATE_BRICKS)));
    public static final DeferredBlock<Block> POLISHED_SHALE_SLAB = register("polished_shale_slab", () ->
            new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_SLAB).sound(SoundType.DEEPSLATE_BRICKS)));
    public static final DeferredBlock<Block> SHALE_BRICKS = register("shale_bricks", () ->
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICKS)));
    public static final DeferredBlock<Block> SHALE_BRICK_STAIRS = register("shale_brick_stairs", () ->
            new StairBlock(SHALE_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_STAIRS)));
    public static final DeferredBlock<Block> SHALE_BRICK_SLAB = register("shale_brick_slab", () ->
            new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_SLAB)));
    public static final DeferredBlock<Block> SHALE_PILLAR = register("shale_pillar", () ->
            new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICKS)));
    public static final DeferredBlock<Block> CHISELED_SHALE_PILLAR = register("chiseled_shale_pillar", () ->
            new OddDirectionalBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICKS)));


    public static final DeferredBlock<Block> ROUGH_QUARTZ = register("rough_quartz", () ->
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK)));
    public static final DeferredBlock<Block> ROUGH_QUARTZ_STAIRS = register("rough_quartz_stairs", () ->
            new StairBlock(ROUGH_QUARTZ.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_STAIRS)));
    public static final DeferredBlock<Block> ROUGH_QUARTZ_SLAB = register("rough_quartz_slab", () ->
            new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_SLAB)));


    public static final DeferredBlock<Block> QUARTZ_SAND = register("quartz_sand", () ->
            new ColoredFallingBlock(new ColorRGBA(14010806), BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM)/*.sound(OddSoundType.QUARTZ_SAND)*/));
    public static final DeferredBlock<Block> SUSPICIOUS_QUARTZ_SAND = register("suspicious_quartz_sand", () ->
            new BrushableBlock(OddBlocks.QUARTZ_SAND.get(), SoundEvents.BRUSH_SAND, SoundEvents.BRUSH_SAND_COMPLETED, BlockBehaviour.Properties.ofFullCopy(Blocks.SUSPICIOUS_SAND).mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.SNARE)/*.sound(OddSoundType.SUSPICIOUS_QUARTZ_SAND)*/));
    public static final DeferredBlock<Block> QUARTZ_GLASS = register("quartz_glass", () ->
            new StainedGlassBlock(DyeColor.WHITE, BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_STAINED_GLASS)));
    public static final DeferredBlock<Block> QUARTZ_GLASS_PANE = register("quartz_glass_pane", () ->
            new IronBarsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE)));


    public static final DeferredBlock<Block> SHORESTONE = register("shorestone", () ->
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE)));
    public static final DeferredBlock<Block> SHORESTONE_BRICKS = register("shorestone_bricks", () ->
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICKS)));
    public static final DeferredBlock<Block> SHORESTONE_BRICK_STAIRS = register("shorestone_brick_stairs", () ->
            new StairBlock(SHORESTONE_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_STAIRS)));
    public static final DeferredBlock<Block> SHORESTONE_BRICK_SLAB = register("shorestone_brick_slab", () ->
            new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_BRICK_SLAB)));

    public static final DeferredBlock<Block> RUSTY_BASALT = register("rusty_basalt", () ->
            new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BASALT)));
    public static final DeferredBlock<Block> POLISHED_RUSTY_BASALT = register("polished_rusty_basalt", () ->
            new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_BASALT)));
    public static final DeferredBlock<Block> SMOOTH_RUSTY_BASALT = register("smooth_rusty_basalt", () ->
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_BASALT)));


//    public static final DeferredBlock<Block> TRAP_SPAWNER = register("trap_spawner", () ->
//            new TrapSpawnerBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SPAWNER)));
    public static final DeferredBlock<Block> CATACOMBS_GATEWAY = BLOCK.register("catacombs_gateway", () ->
            new CatacombsGatewayBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_PORTAL).noCollission()));

    public static final DeferredBlock<Block> DEBUG_BLOCK = BLOCK.register("debug_block", () ->
            new Block(BlockBehaviour.Properties.of()));



    public static <T extends Block> DeferredBlock<T> register(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCK.register(name, block);
        OddItems.ITEM.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));
        return toReturn;
    }


    public static void blockAliases() {
        if (ModList.get().isLoaded("farmersdelight")) {
            OddBlocks.BLOCK.addAlias(OddsNEnds.id("algae_crate"),OddsNEnds.id("algae_bag"));
        }
    }

    public static void init(IEventBus bus) {
        blockAliases();
        BLOCK.register(bus);
    }
}
