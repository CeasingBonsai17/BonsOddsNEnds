package net.bon.oddsnends.registries;

import net.bon.oddsnends.OddsNEnds;
import net.bon.oddsnends.type.entities.block.CatacombsGatewayBlockEntity;
import net.bon.oddsnends.type.entities.block.TrapSpawnerBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class OddBlockEntityTypes {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, OddsNEnds.MOD_ID);


//    public static final Supplier<BlockEntityType<TrapSpawnerBlockEntity>> TRAP_SPAWNER = BLOCK_ENTITY.register("trapped_spawner", () ->
//            BlockEntityType.Builder.of(TrapSpawnerBlockEntity::new, OddBlocks.TRAP_SPAWNER.get()).build(null));
    public static final Supplier<BlockEntityType<CatacombsGatewayBlockEntity>> CATACOMBS_GATEWAY = BLOCK_ENTITY.register("catacombs_gateway", () ->
            BlockEntityType.Builder.of(CatacombsGatewayBlockEntity::new, OddBlocks.CATACOMBS_GATEWAY.get()).build(null));

    public static void init(IEventBus bus) {
        BLOCK_ENTITY.register(bus);
    }
}