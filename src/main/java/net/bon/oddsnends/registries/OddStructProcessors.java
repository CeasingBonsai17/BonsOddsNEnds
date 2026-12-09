package net.bon.oddsnends.registries;

import net.bon.oddsnends.OddsNEnds;
import net.bon.oddsnends.type.processors.NoiseBlockPaletteProcessor;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class OddStructProcessors {
    public static final DeferredRegister<StructureProcessorType<?>> PROCESSOR = DeferredRegister.create(BuiltInRegistries.STRUCTURE_PROCESSOR, OddsNEnds.MOD_ID);

    public static final Supplier<StructureProcessorType<NoiseBlockPaletteProcessor>> NOISE_BLOCK_PALETTE = PROCESSOR.register("noise_block_palette", () -> () -> NoiseBlockPaletteProcessor.CODEC);



    public static void init(IEventBus bus) {
        PROCESSOR.register(bus);
    }
}
