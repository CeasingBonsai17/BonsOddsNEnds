package net.bon.oddsnends.registries;

import net.bon.oddsnends.OddsNEnds;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.structures.WoodlandMansionStructure;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class OddStructTypes {
    public static final DeferredRegister<StructureType<?>> PROCESSOR = DeferredRegister.create(BuiltInRegistries.STRUCTURE_TYPE, OddsNEnds.MOD_ID);

    public static final Supplier<StructureType<WoodlandMansionStructure>> CATACOMBS_MAZE = PROCESSOR.register("catacombs_maze", () -> () -> WoodlandMansionStructure.CODEC);



    public static void init(IEventBus bus) {
        PROCESSOR.register(bus);
    }
}
