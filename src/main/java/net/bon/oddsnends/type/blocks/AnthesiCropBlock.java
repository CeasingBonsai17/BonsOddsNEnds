package net.bon.oddsnends.type.blocks;

import net.bon.oddsnends.OddConfig;
import net.bon.oddsnends.registries.OddItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.common.CommonHooks;

public class AnthesiCropBlock extends CropBlock {
    public static final IntegerProperty AGE = BlockStateProperties.AGE_7;
    public static final BooleanProperty PERSISTENT = BlockStateProperties.PERSISTENT;
    private static final VoxelShape[] SHAPE_BY_AGE = new VoxelShape[] {
            Block.box(4, 10, 4, 12, 16, 12),
            Block.box(4, 7, 4, 12, 16, 12),
            Block.box(2, 5, 2, 14, 16, 14),
            Block.box(2, 2, 2, 14, 16, 14),
            Block.box(2, 0, 2, 14, 16, 14),
            Block.box(2, 0, 2, 14, 16, 14),
            Block.box(2, 0, 2, 14, 16, 14),
            Block.box(2, 0, 2, 14, 16, 14)};

    public AnthesiCropBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(getAgeProperty(), 0).setValue(PERSISTENT, false));
    }

    @Override
    public float getMaxHorizontalOffset() {
        float offset;
        if (OddConfig.ANTHESI_CROP_XZ_RANDOMIZATION.get()) {
            offset = super.getMaxHorizontalOffset();
        } else {
            offset = 0.0f;
        }
        return offset;
    }

    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int age = getAge(state);
        float f = getGrowthSpeed(defaultBlockState(), level, pos);
        if (!state.getValue(PERSISTENT) && level.isAreaLoaded(pos, 1) && level.getRawBrightness(pos, 0) >= 9 && age < getMaxAge() && CommonHooks.canCropGrow(level, pos, state, random.nextInt((int)(25.0F / f) + 1) == 0)) {
            level.setBlock(pos, getStateForAge(age + 1), 2);
            CommonHooks.fireCropGrowPost(level, pos, state);
        }
    }

    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos blockpos = pos.above();
        return state.getBlock() == this ? level.getBlockState(blockpos).canSustainPlant(level, blockpos, Direction.DOWN, defaultBlockState()).isTrue() : this.mayPlaceOn(level.getBlockState(blockpos), level, blockpos);
    }

    protected boolean mayPlaceOn(BlockState state, BlockGetter view, BlockPos pos) {
        return state.is(BlockTags.DIRT) || state.is(Blocks.FARMLAND);
    }

    @Override
    public ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!player.isSecondaryUseActive()) {
            ItemStack itemStack = player.getItemInHand(hand);
            if (itemStack.is(Items.SHEARS)) {
                level.setBlockAndUpdate(pos, defaultBlockState().setValue(AGE, state.getValue(AGE)).setValue(PERSISTENT, true));
                level.playSound(player, pos, SoundEvents.GROWING_PLANT_CROP, SoundSource.BLOCKS);
                if (!player.isCreative()) {
                    itemStack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
                } if (!level.isClientSide()) {
                    player.awardStat(Stats.ITEM_USED.get(itemStack.getItem()));
                }
                return ItemInteractionResult.sidedSuccess(level.isClientSide);
            } if (OddConfig.CLICK_HARVEST_ANTHESI.get() && state.getValue(AGE) == 7) {
                level.playSound(player, pos.getX(), pos.getY(), pos.getZ(), SoundEvents.CAVE_VINES_BREAK, SoundSource.BLOCKS, 1.0f, 1.0f);
                level.setBlockAndUpdate(pos, this.defaultBlockState().setValue(AGE, 0).setValue(PERSISTENT, false));
                Block.popResource(level, pos, new ItemStack(OddItems.ANTHESI_FRUIT.get(), 2));
                return ItemInteractionResult.sidedSuccess(level.isClientSide);
            }
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    protected IntegerProperty getAgeProperty() {
        return AGE;
    }

    public int getMaxAge() {
        return 7;
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    protected ItemLike getBaseSeedId() {
        return OddItems.ANTHESI_PIT.get();
    }
    
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> state) {
        state.add(AGE, PERSISTENT);
    }

    public VoxelShape getShape(BlockState state, BlockGetter view, BlockPos pos, CollisionContext context) {
        return SHAPE_BY_AGE[this.getAge(state)];
    }
}