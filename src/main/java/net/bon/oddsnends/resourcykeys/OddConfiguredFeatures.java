package net.bon.oddsnends.resourcykeys;

import net.bon.oddsnends.OddsNEnds;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class OddConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> CIDERINE = registerKey("ciderine");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LUSH_CIDERINE = registerKey("lush_ciderine");


    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, OddsNEnds.id(name));
    }
}