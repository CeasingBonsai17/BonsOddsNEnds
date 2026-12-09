package net.bon.oddsnends.type.blocks;

import net.bon.oddsnends.registries.OddBlocks;
import net.bon.oddsnends.registries.OddItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;

public class GiantPadmaBlock extends DirectionalPlantBlock implements BonemealableBlock {
    public Boolean sheared;

    public GiantPadmaBlock(Properties properties, boolean sheared) {
        super (8, 1, properties, false);
        this.sheared = sheared;
    }

    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        level.setBlockAndUpdate(pos, OddBlocks.GIANT_PADMA.get().defaultBlockState().setValue(FACING, state.getValue(FACING)).setValue(WATERLOGGED, state.getValue(WATERLOGGED)));
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return sheared;
    }

    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
            ItemStack itemStack = player.getItemInHand(hand);
            if (!sheared && itemStack.is(Items.SHEARS)) {
                level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.SHEEP_SHEAR, SoundSource.BLOCKS, 1.0f, 1.0f);
                level.setBlockAndUpdate(pos, OddBlocks.SHEARED_GIANT_PADMA.get().defaultBlockState().setValue(FACING, state.getValue(FACING)).setValue(WATERLOGGED, state.getValue(WATERLOGGED)));
                GiantPadmaBlock.dropGiantPadmaPetals(level, pos);
                if (!player.isCreative()) {
                    itemStack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
                }
                if (!level.isClientSide()) player.awardStat(Stats.ITEM_USED.get(itemStack.getItem()));
                return ItemInteractionResult.sidedSuccess(level.isClientSide);
            }
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }
    public static void dropGiantPadmaPetals(Level level, BlockPos pos) {
        GiantPadmaBlock.popResource(level, pos, new ItemStack(OddItems.GIANT_PADMA_PETAL.get(), 4));
    }
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, WATERLOGGED);
    }
}