package net.bon.oddsnends.registries;

import net.bon.oddsnends.OddsNEnds;
import net.hecco.bountifulfares.BountifulFaresUtil;
import net.hecco.bountifulfares.definition.block.custom.AppleBlock;
import net.hecco.bountifulfares.definition.block.custom.OrangeBlock;
import net.hecco.bountifulfares.definition.block.custom.PicketsBlock;
import net.hecco.bountifulfares.definition.block.custom.TrellisBlock;
import net.hecco.bountifulfares.definition.item.custom.EdibleJarItem;
import net.hecco.bountifulfares.definition.item.custom.LiquidJarItem;
import net.hecco.bountifulfares.registry.content.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.fml.ModList;

import java.util.List;

public class BountifulFaresCompat {
    public static void register() {
        OddBlocks.register("ciderine_block", () -> new CiderineBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.5F).instrument(NoteBlockInstrument.DIDGERIDOO).sound(SoundType.WOOD)));
        OddBlocks.register("ciderine_trellis", () -> new TrellisBlock(BlockBehaviour.Properties.of().noOcclusion().strength(1.0F).sound(BFSoundTypes.LIGHT_WOOD).mapColor(MapColor.NONE).instrument(NoteBlockInstrument.BASS).randomTicks().noOcclusion()));
        OddBlocks.register("ciderine_pickets", () -> new PicketsBlock(BlockBehaviour.Properties.of().ignitedByLava().mapColor(MapColor.NONE).strength(0.5F).sound(BFSoundTypes.LIGHT_WOOD).instrument(NoteBlockInstrument.BASS).forceSolidOff().noOcclusion()));

        OddItems.ITEM.register("ciderine_compote_jar", () -> new EdibleJarItem(List.of(new MobEffectInstance(BFEffects.ENRICHMENT, 1200, 0)), SoundEvents.HONEY_DRINK, new Item.Properties().stacksTo(16).craftRemainder(BFItems.CUP.get()).food((new FoodProperties.Builder()).nutrition(6).saturationModifier(0.4F).effect(new MobEffectInstance(BFEffects.ENRICHMENT, 1200, 0), 1.0F).build()).craftRemainder(BFItems.CUP.get())));
        OddItems.ITEM.register("ciderine_cider_cup", () -> new LiquidJarItem((new Item.Properties()).stacksTo(16).craftRemainder(BFItems.CUP.get()).food((new FoodProperties.Builder()).nutrition(6).saturationModifier(0.6F).build())));
        OddItems.ITEM.register("candied_ciderine", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().fast().nutrition(2).saturationModifier(0.2f).build())));
        OddItems.ITEM.register("candied_laco_bean", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3f).fast().build())));
    }

    public static class CiderineBlock extends OrangeBlock {
        public CiderineBlock(Properties properties) {
            super(properties);
        }

        public Item getFruitItem() {
            return OddItems.CIDERINE.get();
        }
    }
}