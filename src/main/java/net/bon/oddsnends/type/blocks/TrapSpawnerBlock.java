package net.bon.oddsnends.type.blocks;

import com.mojang.serialization.MapCodec;
import net.bon.oddsnends.registries.OddBlockEntityTypes;
import net.bon.oddsnends.type.entities.block.TrapSpawnerBlockEntity;
import net.bon.oddsnends.type.enums.DungeonSpawnerType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import org.jetbrains.annotations.Nullable;

public class TrapSpawnerBlock {// extends BaseEntityBlock {
//    public static final EnumProperty<DungeonSpawnerType> TYPE = EnumProperty.create("type", DungeonSpawnerType.class);
//    public TrapSpawnerBlock(Properties properties) {
//        super(properties);
//    }
//
////    @Nullable
////    @Override
////    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
////        return level.isClientSide ? null : createTickerHelper(blockEntityType, OddBlockEntityTypes.TRAP_SPAWNER.get(), TrapSpawnerBlockEntity::serverTick);
////    }
//
//    @Override
//    protected RenderShape getRenderShape(BlockState state) {
//        return RenderShape.MODEL;
//    }
//
//    @Override
//    protected MapCodec<? extends BaseEntityBlock> codec() {
//        return simpleCodec(TrapSpawnerBlock::new);
//    }
//
//    @Nullable
//    @Override
//    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
//        return new TrapSpawnerBlockEntity(pos, state);
//    }
//
//    @Override
//    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
//        builder.add(TYPE);
//    }
}
