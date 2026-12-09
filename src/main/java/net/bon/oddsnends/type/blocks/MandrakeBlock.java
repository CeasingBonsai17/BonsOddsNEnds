package net.bon.oddsnends.type.blocks;

import com.mojang.serialization.MapCodec;
import net.bon.oddsnends.OddConfig;
import net.bon.oddsnends.registries.OddBlocks;
import net.bon.oddsnends.registries.OddItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

public class MandrakeBlock extends BushBlock {
    public static final BooleanProperty GROWING = BooleanProperty.create("growing");
    public MandrakeBlock(BlockBehaviour.Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(GROWING, false));
    }

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return simpleCodec(MandrakeBlock::new);
    }

    @Override
    protected @NotNull InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (OddConfig.CLICK_HARVEST_MANDRAKES.get() && state.getValue(GROWING)) {
            level.setBlock(pos, OddBlocks.MANDRAKE_CROP.get().defaultBlockState(), 11);
            level.playSound(player, pos, SoundEvents.CAVE_VINES_BREAK, SoundSource.BLOCKS);
            popResource(level, pos, new ItemStack(OddItems.MANDRAKE.get(), 1));
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos blockpos = pos.below();
        boolean land = level.getBlockState(blockpos).is(Blocks.FARMLAND);
        return state.getValue(GROWING) ? land : level.getBlockState(blockpos).is(BlockTags.DIRT) || land;
    }

    public VoxelShape getShape(BlockState state, BlockGetter view, BlockPos pos, CollisionContext context) {
        return Block.box(2, 0, 2, 14, 8, 14);
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> state) {
        state.add(GROWING);
    }
}