package net.bon.oddsnends.type.blocks;

import net.bon.oddsnends.registries.OddParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import team.lodestar.lodestone.systems.particle.SimpleParticleOptions.ParticleSpritePicker;
import team.lodestar.lodestone.systems.particle.builder.WorldParticleBuilder;
import team.lodestar.lodestone.systems.particle.data.GenericParticleData;
import team.lodestar.lodestone.systems.particle.data.color.ColorParticleData;
import team.lodestar.lodestone.systems.particle.render_types.LodestoneWorldParticleRenderType;

import javax.annotation.Nullable;

public class MistySmoothManastoneBlock extends Block {
    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public MistySmoothManastoneBlock(Properties properties) {
        super(properties);
    }

    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return defaultBlockState().setValue(FACING, ctx.getClickedFace());
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        BlockState upState  = level.getBlockState(pos.above());
        if (level.isClientSide) {
            for (int count=0; count<3; ++count) {
                double distanceX = random.nextDouble() + random.nextIntBetweenInclusive(-3, 3),
                        distanceY0 = random.nextDouble() + random.nextIntBetweenInclusive(-3, 3),
                        distanceZ = random.nextDouble() + random.nextIntBetweenInclusive(-3, 3);

                Direction facing = state.getValue(FACING);
                if(random.nextBoolean()) {
                    if (facing == Direction.UP && (upState.isAir() || upState.is(Blocks.WATER))) {
                        makeMist(level, pos, random, distanceX, upState.is(Blocks.WATER) ? 2 : 1, distanceZ);
                    } else {
                        makeMist(level, pos, random, distanceX, distanceY0, distanceZ);
                    }
                }
            }
        }
    }


    public void makeMist(Level level, BlockPos pos, RandomSource random, double distanceX, double distanceY, double distanceZ) {
        WorldParticleBuilder.create(OddParticleTypes.CATACOMBS_MIST.get()).enableNoClip()
                .setRenderType(LodestoneWorldParticleRenderType.TRANSPARENT).setSpritePicker(ParticleSpritePicker.RANDOM_SPRITE)
                .setNaturalLighting().setLifetime(48).setColorData(ColorParticleData.create(0.80f, 0.80f, 0.85f))
                .setScaleData(GenericParticleData.create(1 + random.nextFloat())).setTransparencyData(GenericParticleData.create(0.4f, 0.3f, 0.1f))
                .spawn(level, pos.getX() + distanceX, pos.getY() + distanceY, pos.getZ() + distanceZ);
    }

    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> state) {
        state.add(FACING);
    }
}