package net.bon.oddsnends.type.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.ParticleUtils;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

public class DungeonSteelBlock extends Block {
    public static final BooleanProperty SUBMERGED = BooleanProperty.create("submerged");

    public DungeonSteelBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(SUBMERGED, false));
    }

    public BlockState updateShape(BlockState state, Direction direction, BlockState blockState, LevelAccessor level, BlockPos pos, BlockPos blockPos) {
        return direction == Direction.UP ? state.setValue(SUBMERGED, isWater(blockState)) : super.updateShape(state, direction, blockState, level, pos, blockPos);
    }

    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        LevelAccessor levelaccessor = context.getLevel();
        BlockPos blockpos = context.getClickedPos();
        return defaultBlockState().setValue(SUBMERGED, isWater(levelaccessor.getBlockState(blockpos.above())));
    }

    private boolean isWater(BlockState state) {
        return state.is(Blocks.WATER);
    }

    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(SUBMERGED)) {
            for(int count=3;count>0;--count) {
                ParticleUtils.spawnParticleOnFace(level, pos, Direction.UP, ParticleTypes.BUBBLE, new Vec3(0,0,0),1);
            }
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SUBMERGED);
    }
}
