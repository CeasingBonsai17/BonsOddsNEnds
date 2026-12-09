package net.bon.oddsnends.type.growers;

import net.bon.oddsnends.resourcykeys.OddConfiguredFeatures;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class OddTreeGrowers {
    public static final TreeGrower CIDERINE = new TreeGrower(
            "ciderine",
            0.2F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(OddConfiguredFeatures.CIDERINE),
            Optional.of(OddConfiguredFeatures.LUSH_CIDERINE),
            Optional.empty(),
            Optional.empty()
    );
}