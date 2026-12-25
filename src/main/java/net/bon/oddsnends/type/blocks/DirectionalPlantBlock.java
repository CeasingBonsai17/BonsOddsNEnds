package net.bon.oddsnends.type.blocks;

import net.bon.oddsnends.resourcykeys.OddUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.material.Fluids;

import java.util.Arrays;
import java.util.List;

public class DirectionalPlantBlock extends AmethystClusterBlock implements BonemealableBlock {
    int newPlantCount = 0;
    public boolean bonemealable;
    public DirectionalPlantBlock(int height, int xzOffset, Properties properties, boolean bonemealable) {
        super(height, xzOffset, properties);
        this.bonemealable = bonemealable;
    }

    public List<BlockPos> mealPosList(LevelReader level, BlockPos pos, BlockState state) {
        List<BlockPos> neighborPositions = OddUtil.neighborPos(pos);
        List<BlockPos> validPositions = new java.util.ArrayList<>(List.of());

        for(BlockPos pos1 : neighborPositions) {
            if(canSurvive(state, level, pos1) && (level.getBlockState(pos1).isAir() || level.getBlockState(pos1).is(Blocks.WATER))) validPositions.add(pos1);
        }

        return validPositions;
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        List<BlockPos> validPositions = mealPosList(level, pos, state);
        if(validPositions.size() == 1) newPlantCount = 1;

        return this.bonemealable && !validPositions.isEmpty();
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        if(newPlantCount == 0) newPlantCount = random.nextIntBetweenInclusive(1, 2);
        for (int count = 0; count < newPlantCount; count++) {
            List<BlockPos> validPositions = mealPosList(level, pos, state);
            BlockPos placedPos = validPositions.get(random.nextIntBetweenInclusive(0, validPositions.size() - 1));
            level.setBlock(placedPos, state.setValue(WATERLOGGED, level.getFluidState(placedPos).getType() == Fluids.WATER), 11);
        }
        newPlantCount = 0;
    }
}
