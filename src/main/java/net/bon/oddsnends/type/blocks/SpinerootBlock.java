package net.bon.oddsnends.type.blocks;

import com.mojang.serialization.MapCodec;
import net.jadenxgamer.elysium_api.api.util.ElysiumTimeTracker;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class SpinerootBlock extends BushBlock {
    public static final IntegerProperty STAGE = IntegerProperty.create("root_stage", 0, 3);
    int tickCount = 10;

    public SpinerootBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(STAGE, 1));
    }

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return simpleCodec(SpinerootBlock::new);
    }

//
//            if (tickCount != 0) tickCount = tickCount -1;
//
//            if(tickCount == 0 && !entity.isSteppingCarefully() && state.getValue(STAGE) != 3) {
//                level.setBlock(pos, state.setValue(STAGE, state.getValue(STAGE) +1), 2);
//                tickCount = 10;
//            }
//
//            if (state.getValue(STAGE) == 3) {
//                if(entity instanceof LivingEntity) {
//                    entity.hurt(entity.damageSources().cactus(), 1.5f);
//                }
//                setStageAndScheduleTick(state, level, pos, 3, 40);
//            }
    public void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (!level.isClientSide) {
            if (state.getValue(STAGE) == 0) {
                setStageAndScheduleTick(state, level, pos, 1, 10);
            } if (state.getValue(STAGE) == 1 && !entity.isSteppingCarefully()) {
                setStageAndScheduleTick(state, level, pos, 2, 10);
            }
            if (state.getValue(STAGE) == 3) {
                if(entity instanceof LivingEntity) {
                    entity.hurt(entity.damageSources().cactus(), 1.5f);
                }
                setStageAndScheduleTick(state, level, pos, 3, 10);
            }
        }
    }
    private void setStageAndScheduleTick(BlockState state, Level level, BlockPos pos, int stage, int delay) {
        level.setBlock(pos, state.setValue(STAGE, stage), 2);
        level.scheduleTick(pos, this, delay);
        level.gameEvent(null, GameEvent.BLOCK_CHANGE, pos);
    }

//    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource source) {
//        if (state.getValue(STAGE) == 3) {
//            setStageAndScheduleTick(state, level, pos, 2, 10);
//        } if (state.getValue(STAGE) == 2) {
//            setStageAndScheduleTick(state, level, pos, 1, 10);
//        } else if (state.getValue(STAGE) == 1) {
//            setStageAndScheduleTick(state, level, pos, 0, 10);
//        }
//    }

    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource source) {
        if (state.getValue(STAGE) == 2) {
            setStageAndScheduleTick(state, level, pos, 3, 10);
        } else if (state.getValue(STAGE) == 3) {
            setStageAndScheduleTick(state, level, pos, 0, 10);
            level.playSound(null, pos, SoundEvents.CAVE_VINES_FALL, SoundSource.BLOCKS);
        }
    }

    public VoxelShape getShape(BlockState state, BlockGetter view, BlockPos pos, CollisionContext context) {
        return Block.box(1, 0, 1, 15, 4, 15);
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> state) {
        state.add(STAGE);
    }
}