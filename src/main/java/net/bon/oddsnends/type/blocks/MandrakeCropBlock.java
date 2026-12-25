package net.bon.oddsnends.type.blocks;

import com.mojang.serialization.MapCodec;
import net.bon.oddsnends.registries.OddBlocks;
import net.bon.oddsnends.registries.OddItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MandrakeCropBlock extends BushBlock implements BonemealableBlock {
    public static final IntegerProperty AGE = BlockStateProperties.AGE_2;
    private static final VoxelShape[] SHAPE_BY_AGE = new VoxelShape[]{Block.box(2.0, 0.0, 2.0, 14.0, 2.0, 14.0), Block.box(2.0, 0.0, 2.0, 14.0, 4.0, 14.0), Block.box(2.0, 0.0, 2.0, 14.0, 6.0, 14.0)};

    public MandrakeCropBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return null;
    }

    protected IntegerProperty getAgeProperty() {
        return AGE;
    }

    public int getMaxAge() {
        return 3;
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(OddItems.MANDRAKE_SEEDS.get());
    }

    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource source) {
        if (source.nextInt(2) != 0 && state.getValue(AGE) <= 1) {
            super.randomTick(state, level, pos, source);
        } if (source.nextInt(2) != 0 && state.getValue(AGE) == 2) {
            level.setBlockAndUpdate(pos, OddBlocks.MANDRAKE.get().defaultBlockState().setValue(MandrakeBlock.GROWING, true));
        }
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    public void performBonemeal(ServerLevel level, RandomSource source, BlockPos pos, BlockState state) {
        if(state.getValue(AGE) <= 1) {
            level.setBlockAndUpdate(pos, state.setValue(AGE, state.getValue(AGE) +1));
        } if (state.getValue(AGE) == 2) {
            level.setBlockAndUpdate(pos, OddBlocks.MANDRAKE.get().defaultBlockState().setValue(MandrakeBlock.GROWING, true));
        }
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> state) {
        state.add(AGE);
    }

    public VoxelShape getShape(BlockState state, BlockGetter view, BlockPos pos, CollisionContext context) {
        return SHAPE_BY_AGE[state.getValue(AGE)];
    }
}