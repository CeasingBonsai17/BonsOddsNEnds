package net.bon.oddsnends.registries;

import net.bon.oddsnends.OddsNEnds;
import net.jadenxgamer.elysium_api.api.registry.ElysiumReflection;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

public class OddCompat {

    private static class FarmersDelight {
        public static void register() {
            if(ModList.get().isLoaded("farmersdelight")) {
                BlockBehaviour.Properties crate = BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F).sound(SoundType.WOOD);

                OddBlocks.register("ciderine_cabinet", () ->  ElysiumReflection.createBlock()
                        .className("vectorwing.farmersdelight.common.block.CabinetBlock")
                        .constructorValues(BlockBehaviour.Properties.ofFullCopy(Blocks.BARREL)));
                OddBlocks.register("ciderine_crate", () ->  new Block(crate));
                OddBlocks.register("anthesi_crate", () ->  new Block(crate));
                OddBlocks.register("laco_bean_bag", () ->  new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL)));
                OddBlocks.register("algae_bag", () ->  new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL)));
                OddBlocks.register("mandrake_crate", () ->  new Block(crate));
                OddBlocks.register("peeled_mandrake_crate", () ->  new Block(crate));


                OddItems.ITEM.register("anthesi_cake_slice", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(1.5f).alwaysEdible().build())));
                OddItems.ITEM.register("ciderine_cider", () -> ElysiumReflection.createItem()
                        .className("vectorwing.farmersdelight.common.item.DrinkableItem")
                        .constructorValues(new Item.Properties().food(new FoodProperties.Builder().saturationModifier(0.2f).effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 1000), 1.0f).alwaysEdible().build()), true, false));
            }
        }
    }

    private static class Neapolitan {
        public static void register() {
            if(ModList.get().isLoaded("neapolitan")) {
                ElysiumReflection.ReflectionBuilder<Item> icecream_item = ElysiumReflection.createItem().className("com.teamabnormals.neapolitan.common.item.IceCreamItem");
                ElysiumReflection.ReflectionBuilder<Item> milkshake_item = ElysiumReflection.createItem().className("com.teamabnormals.neapolitan.common.item.MilkshakeItem");
                BlockBehaviour.Properties ice_cream_block = BlockBehaviour.Properties.of().instrument(NoteBlockInstrument.CHIME).strength(0.2F).sound(SoundType.SNOW);
                Item.Properties icecream_properties = new Item.Properties().craftRemainder(Items.BOWL).stacksTo(1);
                Item.Properties milkshake_properties = new Item.Properties().craftRemainder(Items.GLASS_BOTTLE).stacksTo(16);

                //i don't care enough to make it better

                OddItems.ITEM.register("laco_slushie", () -> milkshake_item.constructorValues(milkshake_properties.food(new FoodProperties.Builder().nutrition(2).saturationModifier(1.5f).alwaysEdible().build())));
                OddItems.ITEM.register("mandrake_milkshake", () -> milkshake_item.constructorValues(milkshake_properties.food(new FoodProperties.Builder().nutrition(2).saturationModifier(1.5f).alwaysEdible().build())));
                OddItems.ITEM.register("ciderine_milkshake", () -> milkshake_item.constructorValues(milkshake_properties.food(new FoodProperties.Builder().nutrition(2).saturationModifier(1.5f).alwaysEdible()
                        .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 140), 1).build())));
                OddItems.ITEM.register("anthesi_milkshake", () -> milkshake_item.constructorValues(milkshake_properties.food(new FoodProperties.Builder().nutrition(2).saturationModifier(1.5f).alwaysEdible()
                        .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 300), 1).build())));

                OddItems.ITEM.register("laco_sorbet", () -> icecream_item.constructorValues(icecream_properties.food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.4f).build())));
                OddItems.ITEM.register("mandrake_ice_cream", () -> icecream_item.constructorValues(icecream_properties.food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.4f).build())));
                OddItems.ITEM.register("ciderine_ice_cream", () -> icecream_item.constructorValues(icecream_properties.food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.4f)
                        .effect(() -> new MobEffectInstance(MobEffects.ABSORPTION, 140), 1).build())));
                OddItems.ITEM.register("anthesi_ice_cream", () -> icecream_item.constructorValues(icecream_properties.food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.4f)
                        .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 300), 1).build())));

                OddBlocks.register("ciderine_ice_cream_block", () -> new Block(ice_cream_block.mapColor(MapColor.RAW_IRON)));
                OddBlocks.register("anthesi_ice_cream_block", () ->  new Block(ice_cream_block.mapColor(MapColor.TERRACOTTA_WHITE)));
                OddBlocks.register("laco_sorbet_block", () ->  new Block(ice_cream_block.mapColor(MapColor.QUARTZ)));
                OddBlocks.register("mandrake_ice_cream_block", () ->  new Block(ice_cream_block.mapColor(MapColor.SAND)));
            }
        }
    }

    public static void init() {
        FarmersDelight.register();
        Neapolitan.register();

        if(ModList.get().isLoaded("bountifulfares")) {
            BountifulFaresCompat.register();
        }
    }

    public static ItemStack getItem(String string) {
        return BuiltInRegistries.ITEM.get(OddsNEnds.id(string)).getDefaultInstance();
    }

    public static void addCompatToTab(BuildCreativeModeTabContentsEvent event) {
        CreativeModeTab.TabVisibility all = CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS;
        if (event.getTab() == OddTab.ODDSNENDS.get()) {
            if (ModList.get().isLoaded("farmersdelight")) {
                event.insertAfter(getItem("ciderine_hanging_sign"), getItem("ciderine_cabinet"), all);
                event.insertAfter(OddItems.CIDERINE.toStack(), getItem("ciderine_crate"), all);
                event.insertAfter(getItem("ciderine_crate"), getItem("ciderine_cider"), all);
                event.insertAfter(OddItems.LACO_BAR.toStack(), getItem("laco_bean_bag"), all);
                event.insertAfter(OddItems.ALGAE.toStack(), getItem("algae_bag"), all);
                event.insertAfter(OddItems.MANDRAKE.toStack(), getItem("mandrake_crate"), all);
                event.insertAfter(OddItems.PEELED_MANDRAKE.toStack(), getItem("peeled_mandrake_crate"), all);
                event.insertAfter(OddItems.ANTHESI_FRUIT_HALF.toStack(), getItem("anthesi_crate"), all);
                event.insertAfter(OddBlocks.ANTHESI_CAKE.asItem().getDefaultInstance(), getItem("anthesi_cake_slice"), all);
            }
            if (ModList.get().isLoaded("neapolitan")) {
                event.insertAfter(OddItems.CIDERINE.toStack(), getItem("ciderine_ice_cream"), all);
                event.insertAfter(getItem("ciderine_ice_cream"), getItem("ciderine_ice_cream_block"), all);
                event.insertAfter(getItem("ciderine_ice_cream_block"), getItem("ciderine_milkshake"), all);
                event.insertAfter(OddItems.LACO_BAR.toStack(), getItem("laco_sorbet"), all);
                event.insertAfter(getItem("laco_sorbet"), getItem("laco_sorbet_block"), all);
                event.insertAfter(getItem("laco_sorbet_block"), getItem("laco_slushie"), all);
                event.insertAfter(OddItems.PEELED_MANDRAKE.toStack(), getItem("mandrake_ice_cream"), all);
                event.insertAfter(getItem("mandrake_ice_cream"), getItem("mandrake_ice_cream_block"), all);
                event.insertAfter(getItem("mandrake_ice_cream_block"), getItem("mandrake_milkshake"), all);
                event.insertAfter(OddItems.ANTHESI_FRUIT_HALF.toStack(), getItem("anthesi_ice_cream"), all);
                event.insertAfter(getItem("anthesi_ice_cream"), getItem("anthesi_ice_cream_block"), all);
                event.insertAfter(getItem("anthesi_ice_cream_block"), getItem("anthesi_milkshake"), all);
            }
            if (ModList.get().isLoaded("bountifulfares")) {
                event.insertAfter(getItem("ciderine_hanging_sign"), getItem("ciderine_trellis"), all);
                event.insertAfter(getItem("ciderine_trellis"), getItem("ciderine_pickets"), all);
                event.insertAfter(OddItems.CIDERINE.toStack(), getItem("ciderine_block"), all);
                event.insertAfter(getItem("ciderine_block"), getItem("candied_ciderine"), all);
                event.insertAfter(getItem("candied_ciderine"), getItem("ciderine_compote_jar"), all);
                event.insertAfter(getItem("ciderine_compote_jar"), getItem("ciderine_cider_cup"), all);
                event.insertAfter(OddItems.LACO_BAR.toStack(), getItem("candied_laco_bean"), all);
            }
        }
    }
}
