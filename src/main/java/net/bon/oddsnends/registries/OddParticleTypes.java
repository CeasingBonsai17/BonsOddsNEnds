package net.bon.oddsnends.registries;

import net.bon.oddsnends.OddsNEnds;
import net.bon.oddsnends.type.entities.block.CatacombsGatewayBlockEntity;
import net.bon.oddsnends.type.entities.block.TrapSpawnerBlockEntity;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import team.lodestar.lodestone.systems.particle.world.type.LodestoneWorldParticleType;

import java.util.function.Supplier;

public class OddParticleTypes {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPE = DeferredRegister.create(Registries.PARTICLE_TYPE, OddsNEnds.MOD_ID);

    public static final Supplier<LodestoneWorldParticleType> CATACOMBS_MIST = PARTICLE_TYPE.register("catacombs_mist", LodestoneWorldParticleType::new);

    public static void init(IEventBus bus) {
        PARTICLE_TYPE.register(bus);
    }
}
