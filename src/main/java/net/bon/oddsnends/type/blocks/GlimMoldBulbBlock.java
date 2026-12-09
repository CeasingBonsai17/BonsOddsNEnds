package net.bon.oddsnends.type.blocks;

import com.mojang.serialization.MapCodec;
import net.bon.oddsnends.resourcykeys.OddTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class GlimMoldBulbBlock extends BushBlock {
    public GlimMoldBulbBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return simpleCodec(GlimMoldBulbBlock::new);
    }

    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos blockpos = pos.above();
        return level.getBlockState(blockpos).is(OddTags.GLIMMOLD_CAN_GROW_ON) && level.getBlockState(blockpos).isFaceSturdy(level, blockpos, Direction.DOWN);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Block.box(2, 4, 2, 14, 16, 14);
    }
}