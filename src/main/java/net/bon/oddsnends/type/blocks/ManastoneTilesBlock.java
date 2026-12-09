package net.bon.oddsnends.type.blocks;

import net.jadenxgamer.elysium_api.impl.core.block.SolidStructureVoidBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;

public class ManastoneTilesBlock extends Block {
    public static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.HORIZONTAL_AXIS;

    public ManastoneTilesBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(AXIS, Direction.Axis.X));
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos pos = context.getClickedPos();
        return defaultBlockState().setValue(AXIS, (pos.getX() + pos.getY() + pos.getZ()) % 2 == 0 ? Direction.Axis.X : Direction.Axis.Z);
    }

    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        if (!level.isClientSide) {

            Direction.Axis getAxis = (pos.getX() + pos.getY() + pos.getZ()) % 2 == 0 ? Direction.Axis.X : Direction.Axis.Z;
            if (state.getValue(AXIS) != getAxis) {
                BlockState newState = state.setValue(AXIS, getAxis);
                level.setBlock(pos, newState, 3);
            }
        }

    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AXIS);
    }
}
