package net.bon.oddsnends.type.blocks;

import net.bon.oddsnends.registries.OddBlocks;
import net.bon.oddsnends.resourcykeys.OddTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class SmallManastoneBricksBlock extends Block {
    public static final BooleanProperty NE = BlockStateProperties.NORTH;
    public static final BooleanProperty SE = BlockStateProperties.EAST;
    public static final BooleanProperty SW = BlockStateProperties.SOUTH;
    public static final BooleanProperty NW = BlockStateProperties.WEST;

    public SmallManastoneBricksBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected @NotNull BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        return getState(level, pos);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return getState(ctx.getLevel(), ctx.getClickedPos());
    }

    public BlockState getState(LevelAccessor level, BlockPos pos) {
        List<Boolean> dirState = neighborToState(level, pos);
        return defaultBlockState().setValue(NE, dirState.getFirst()).setValue(SE, dirState.get(1)).setValue(SW, dirState.get(2)).setValue(NW, dirState.getLast());
    }

    public List<Boolean> neighborToState(LevelAccessor level, BlockPos pos) {
        TagKey<Block> valid = OddTags.MANASTONE_BRICK_CONNECTORS;

        List<Boolean> toReturn = new ArrayList<>(List.of());

        for(Direction dir : Direction.Plane.HORIZONTAL) {
            BlockPos getPos = pos.relative(dir);
            BlockState state = level.getBlockState(getPos);

            boolean getReturn = state.is(valid) && state.isFaceSturdy(level, getPos, dir.getOpposite());

            toReturn.add(!getReturn);
        }

        return List.of((toReturn.getFirst() && toReturn.get(1)), (toReturn.get(2) && toReturn.get(1)), (toReturn.get(2) && toReturn.getLast()), (toReturn.getFirst() && toReturn.getLast()));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(NE,SE,SW,NW);
    }
}
