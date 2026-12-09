package net.bon.oddsnends.temp_util;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

@SuppressWarnings({"unused", "deprecation"})
public class WoodRegisterer {

    public static class TabUtils {
        public String namespace;
        public String prefix;
        public boolean hasSigns;
        public List<ItemLike> beforeSigns;

        public TabUtils(String namespace, String prefix, List<ItemLike> beforeSigns) {
            this(namespace, prefix, true, beforeSigns);
        }

        public TabUtils(String namespace, String prefix, boolean hasSigns, List<ItemLike> beforeSigns) {
            this.prefix = prefix;
            this.hasSigns = hasSigns;
            this.namespace = namespace;
            this.beforeSigns = beforeSigns;
        }


        public ItemStack getItem(String string) {
            return BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(namespace, string)).getDefaultInstance();
        }

        public List<ItemStack> listItems() {
            List<ItemStack> names = new ArrayList<>(List.of());

            names.add(getItem(prefix + "_stairs"));
            names.add(getItem(prefix + "_slab"));
            names.add(getItem(prefix + "_fence"));
            names.add(getItem(prefix + "_fence_gate"));
            names.add(getItem(prefix + "_door"));
            names.add(getItem(prefix + "_trapdoor"));
            names.add(getItem(prefix + "_pressure_plate"));
            names.add(getItem(prefix + "_button"));

            if (hasSigns) {
                for (ItemLike items : beforeSigns) {
                    names.add(items.asItem().getDefaultInstance());
                }

                names.add(getItem(prefix + "_sign"));
                names.add(getItem(prefix + "_hanging_sign"));
            }

            return names;
        }

        public void tabItems(CreativeModeTab.Output output) {
            for (int index = 0; index < listItems().size(); ++index) {
                output.accept(listItems().get(index));
            }
        }
    }

    public static class Builder {
        private String namespace;
        private String prefix;
        private SoundType sound = SoundType.WOOD;
        private MapColor mapColor = MapColor.WOOD;
        private Block baseState;
        private BlockSetType blockSetType = BlockSetType.OAK;
        private WoodType woodType = WoodType.OAK;
        private int pressedTicks = 30;
        private boolean noSigns = false;

        public DeferredRegister.Blocks BLOCK;
        public DeferredRegister.Items ITEM;


        public Builder() {
        }

        public Builder namespace(String namespace) {
            this.namespace = namespace;
            //ITEM = DeferredRegister.createItems(namespace);
            //BLOCK = DeferredRegister.createBlocks(namespace);
            return this;
        }

        public Builder prefix(String name) {
            this.prefix = name;
            return this;
        }

        public Builder sound(SoundType type) {
            this.sound = type;
            return this;
        }

        public Builder mapColor(MapColor color) {
            this.mapColor = color;
            return this;
        }

        public Builder baseState(Block block) {
            this.baseState = block;
            return this;
        }

        public Builder autoBaseState() {
            this.baseState = BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath(namespace, prefix + "_planks"));
            return this;
        }

        public Builder blockSetType(BlockSetType type) {
            this.blockSetType = type;
            return this;
        }

        public Builder woodType(WoodType type) {
            this.woodType = type;
            return this;
        }

        public Builder pressedTicks(int ticks) {
            this.pressedTicks = ticks;
            return this;
        }

        public Builder noSigns() {
            this.noSigns = true;
            return this;
        }

        public Builder deferredRegistries(DeferredRegister.Blocks blocks, DeferredRegister.Items items) {
            this.BLOCK = blocks;
            this.ITEM = items;
            return this;
        }

        public Registry build() {
            return new Registry(prefix, sound, mapColor, baseState, blockSetType, woodType, pressedTicks, !noSigns, BLOCK, ITEM);
        }
    }


    // call Builder instead of Registry
    public static class Registry {
        public String prefix;
        public boolean hasSigns;

        public DeferredRegister.Blocks BLOCK;
        public DeferredRegister.Items ITEM;

        public Registry(String prefix, SoundType sound, MapColor mapColor, Block baseState, BlockSetType blockSetType, WoodType woodType, int pressedTicks, boolean hasSigns, DeferredRegister.Blocks BLOCK, DeferredRegister.Items ITEM) {
            this.prefix = prefix;
            this.hasSigns = hasSigns;
            this.BLOCK = BLOCK;
            this.ITEM = ITEM;


            registerBlocks(sound, mapColor, baseState, blockSetType, woodType, pressedTicks);
        }

        public void registerBlocks(SoundType sound, MapColor mapColor, Block baseState, BlockSetType type, WoodType woodType, int pressedTicks) {
            register("_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB).mapColor(mapColor).sound(sound)), true);
            register("_stairs", () -> new StairBlock(baseState.defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS).mapColor(mapColor).sound(sound)), true);
            register("_fence", () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE).mapColor(mapColor).sound(sound)), true);
            register("_fence_gate", () -> new FenceGateBlock(woodType, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE).mapColor(mapColor).sound(sound)), true);
            register("_door", () -> new DoorBlock(type, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).mapColor(mapColor).sound(sound)), true);
            register("_trapdoor", () -> new TrapDoorBlock(type, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR).mapColor(mapColor).sound(sound)), true);
            register("_pressure_plate", () -> new PressurePlateBlock(type, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PRESSURE_PLATE).mapColor(mapColor).sound(sound)), true);
            register("_button", () -> new ButtonBlock(type, pressedTicks, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON).sound(sound)), true);

            if (hasSigns) {
                DeferredBlock<Block> sign = register("_sign", () ->
                        new StandingSignBlock(woodType, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(mapColor).sound(sound)), false);
                DeferredBlock<Block> wall_sign = register("_wall_sign", () ->
                        new WallSignBlock(woodType, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).dropsLike(sign.get()).mapColor(mapColor).sound(sound)), false);
                DeferredBlock<Block> hanging_sign = register("_hanging_sign", () ->
                        new CeilingHangingSignBlock(woodType, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(mapColor).sound(sound)), false);
                DeferredBlock<Block> wall_hanging_sign = register("_wall_hanging_sign", () ->
                        new WallHangingSignBlock(woodType, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).dropsLike(hanging_sign.get()).mapColor(mapColor).sound(sound)), false);

                registerItem("_sign", () -> new SignItem(new Item.Properties().stacksTo(16), sign.get(), wall_sign.get()));
                registerItem("_hanging_sign", () -> new HangingSignItem(hanging_sign.get(), wall_hanging_sign.get(), new Item.Properties()));
            }
        }

        private <T extends Item> void registerItem(String name, Supplier<T> item) {
            ITEM.register(prefix + name, item);
        }

        private <T extends Block> DeferredBlock<T> register(String name, Supplier<T> block, boolean item) {
            DeferredBlock<T> toReturn = BLOCK.register(prefix + name, block);

            if (item) ITEM.register(prefix + name, () -> new BlockItem(toReturn.get(), new Item.Properties()));

            return toReturn;
        }
    }
}
