package net.bon.oddsnends.type.blocks;

import net.bon.oddsnends.resourcykeys.OddUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;

import java.util.Arrays;
import java.util.List;

public class DirectionalPlantBlock extends AmethystClusterBlock implements BonemealableBlock {
    int newPlantCount = 0;
    public boolean bonemealable;
    public DirectionalPlantBlock(int height, int xzOffset, Properties properties, boolean bonemealable) {
        super(height, xzOffset, properties);
        this.bonemealable = bonemealable;
    }

    public static List<BlockPos> horizontalNeighborPos(BlockPos pos) {
        List<BlockPos> neighborPos = new java.util.ArrayList<>(List.of());
        for(Direction dir : Direction.Plane.HORIZONTAL) {
            neighborPos.add(pos);
            neighborPos.add(pos.relative(dir));
            neighborPos.add(pos.relative(dir).relative(dir.getClockWise()));
        }
        return neighborPos;
    }

    public List<BlockPos> mealPosList(LevelReader level, BlockPos pos, BlockState state) {
        List<Direction> directions =  Direction.Plane.HORIZONTAL.stream().toList();

        List<BlockPos> neighborPositions = OddUtil.neighborPos(pos);
        List<BlockPos> validPositions = new java.util.ArrayList<>(List.of());

        BlockPos.MutableBlockPos blockPos = pos.below(2).mutable();

            List<BlockPos> neighborPos = new java.util.ArrayList<>(List.of());
            for(Direction dir : directions) {
                neighborPos.add(pos);
                neighborPos.add(pos.relative(dir));
                neighborPos.add(pos.relative(dir).relative(dir.getClockWise()));
            }


//        for(int count = 3; count > 0; count--) {
//            blockPos.move(Direction.UP);
//            for(Direction dir : directions) {
//                BlockPos blockPos1 = blockPos.relative(dir);
//                BlockPos blockPos2 = blockPos1.relative(dir.getClockWise());
//                neighborPositions.add(blockPos);
//                neighborPositions.add(blockPos1);
//                neighborPositions.add(blockPos2);
//            }
//        }
//


        for(BlockPos pos1 : neighborPositions) {
            if(canSurvive(state, level, pos1) && level.getBlockState(pos1).isAir()) validPositions.add(pos1);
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
            level.setBlock(validPositions.get(random.nextIntBetweenInclusive(0, validPositions.size() - 1)), state, 11);
        }
        newPlantCount = 0;
    }
}
