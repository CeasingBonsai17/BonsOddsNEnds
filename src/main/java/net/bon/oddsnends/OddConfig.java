package net.bon.oddsnends;

import java.util.List;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

public class OddConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue FD_COMPAT_EFFECT_TOOLTIPS = BUILDER
            .comment("Whether to show the tooltip for effects on Farmer's Delight Compat Items")
            .define("FDCompatEffectTooltips", true);
    public static final ModConfigSpec.BooleanValue CIDERINE_REQUIRE_POLLINATION_TO_GROW = BUILDER
            .comment("Whether Ciderine Blossoms need to be pollinated by bees/bats before they can grow")
            .define("ciderineRequirePollinationToGrow", true);
    public static final ModConfigSpec.BooleanValue CIDERINE_CROP_XZ_RANDOMIZATION = BUILDER
            .comment("Whether Ciderine Crops have random positioning on the block they're on")
            .define("ciderineCropXZRandomization", false);
    public static final ModConfigSpec.BooleanValue ANTHESI_CROP_XZ_RANDOMIZATION = BUILDER
            .comment("Whether Anthesi Crops have random positioning on the block they're on")
            .define("anthesiCropXZRandomization", false);
    public static final ModConfigSpec.BooleanValue CLICK_HARVEST_CIDERINES = BUILDER
            .comment("Whether you can click Ciderines to harvest them")
            .define("clickHarvestCiderines", false);
    public static final ModConfigSpec.BooleanValue CLICK_HARVEST_MANDRAKES = BUILDER
            .comment("Whether you can click Mandrakes to harvest them")
            .define("clickHarvestMandrakes", true);
    public static final ModConfigSpec.BooleanValue CLICK_HARVEST_ANTHESI = BUILDER
            .comment("Whether you can click Anthesi crops to harvest them")
            .define("clickHarvestAnthesi", true);

    public static final ModConfigSpec.IntValue MAGIC_NUMBER = BUILDER
            .comment("A magic number")
            .defineInRange("magicNumber", 42, 0, Integer.MAX_VALUE);

    public static final ModConfigSpec.ConfigValue<String> MAGIC_NUMBER_INTRODUCTION = BUILDER
            .comment("What you want the introduction message to be for the magic number")
            .define("magicNumberIntroduction", "The magic number is... ");

    public static final ModConfigSpec.ConfigValue<List<? extends String>> ITEM_STRINGS = BUILDER
            .comment("A list of items to log on common setup.")
            .defineListAllowEmpty("items", List.of("minecraft:iron_ingot"), () -> "", OddConfig::validateItemName);

    static final ModConfigSpec SPEC = BUILDER.build();

    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(ResourceLocation.parse(itemName));
    }
}
