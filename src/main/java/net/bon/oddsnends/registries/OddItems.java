package net.bon.oddsnends.registries;

import net.bon.oddsnends.OddsNEnds;
import net.bon.oddsnends.type.items.AnthesiFruitItem;
import net.bon.oddsnends.type.items.GuidebookItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class OddItems {
    public static final DeferredRegister.Items ITEM = DeferredRegister.createItems(OddsNEnds.MOD_ID);

    public static final DeferredItem<Item> CIDERINE = ITEM.register("ciderine", () ->
            new BlockItem(OddBlocks.CIDERINE.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).build())));
    public static final DeferredItem<Item> CARAMELIZED_CIDERINE = ITEM.register("caramelized_ciderine", () ->
            new Item(new Item.Properties().food(new FoodProperties.Builder().fast().nutrition(2).saturationModifier(0.5f).build())));


    public static final DeferredItem<Item> FLAX_SEEDS = ITEM.register("flax_seeds", () ->
            new ItemNameBlockItem(OddBlocks.FLAX_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> FLAX_FIBERS = ITEM.register("flax_fibers", () ->
            new Item(new Item.Properties()));
    public static final DeferredItem<Item> LINEN_PATCH = ITEM.register("linen_patch", () ->
            new Item(new Item.Properties()));


    public static final DeferredItem<Item> LACO_BEANS = ITEM.register("laco_beans", () ->
            new ItemNameBlockItem(OddBlocks.LACO_CROP.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.4f).build())));
    public static final DeferredItem<Item> LACO_BAR = ITEM.register("laco_bar", () ->
            new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.4f).build())));


    public static final DeferredItem<Item> ALGAE = ITEM.register("algae", () ->
            new BlockItem(OddBlocks.ALGAE.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.1f).fast().build())));

    public static final DeferredItem<Item> GIANT_PADMA_PETAL = ITEM.register("giant_padma_petal", () ->
            new Item(new Item.Properties()));


    public static final DeferredItem<Item> DUNGEON_GUIDEBOOK = ITEM.register("dungeon_guidebook", () ->
            new GuidebookItem(new Item.Properties(), OddsNEnds.MOD_ID, "dungeon_book", 5));

    public static final DeferredItem<Item> MANASTONE_TABLET = ITEM.register("manastone_tablet", () ->
            new ItemNameBlockItem(OddBlocks.MANASTONE_TABLET.get(), new Item.Properties()));


    public static final DeferredItem<Item> MANDRAKE_SEEDS = ITEM.register("mandrake_seeds", () ->
            new ItemNameBlockItem(OddBlocks.MANDRAKE_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> MANDRAKE = ITEM.register("mandrake", () ->
            new BlockItem(OddBlocks.MANDRAKE.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.8f).effect(new MobEffectInstance(MobEffects.CONFUSION, 300), 0.65f).build())));
    public static final DeferredItem<Item> PEELED_MANDRAKE = ITEM.register("peeled_mandrake", () ->
            new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.8f).build())));
    public static final DeferredItem<Item> LACO_COVERED_MANDRAKE = ITEM.register("laco_covered_mandrake", () ->
            new Item(new Item.Properties().craftRemainder(Items.STICK).food(new FoodProperties.Builder().nutrition(7).saturationModifier(0.9f).usingConvertsTo(Items.STICK).build())));


    public static final DeferredItem<Item> ANTHESI_PIT = ITEM.register("anthesi_pit", () ->
            new ItemNameBlockItem(OddBlocks.ANTHESI_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> ANTHESI_FRUIT = ITEM.register("anthesi_fruit", () ->
            new AnthesiFruitItem(new Item.Properties().food( new FoodProperties.Builder().nutrition(4).saturationModifier(0.4f).build()).craftRemainder(OddItems.ANTHESI_PIT.get())));
    public static final DeferredItem<Item> ANTHESI_FRUIT_HALF = ITEM.register("anthesi_fruit_half", () ->
            new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3f).fast().build())));



    private static <T extends Block> DeferredItem<Item> registerCompat(String name, Supplier<? extends Item> block, String mod_id) {
        return ModList.get().isLoaded(mod_id) ? ITEM.register(name, block) : null;
    }
}