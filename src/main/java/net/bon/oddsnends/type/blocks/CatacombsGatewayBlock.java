package net.bon.oddsnends.type.blocks;

import com.mojang.serialization.MapCodec;
import net.bon.oddsnends.OddsNEnds;
import net.bon.oddsnends.OddsNEndsClient;
import net.bon.oddsnends.resourcykeys.OddUtil;
import net.bon.oddsnends.type.entities.block.CatacombsGatewayBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Portal;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.feature.EndPlatformFeature;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.common.util.TriState;
import org.jetbrains.annotations.NotNull;

public class CatacombsGatewayBlock extends Block implements Portal {
    boolean portalFlag = true;

    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;

    protected static final VoxelShape SHAPE = Block.box(0.0, 6.0, 0.0, 16.0, 12.0, 16.0) ;

    @Override
    public @NotNull MapCodec<CatacombsGatewayBlock> codec() {
        return simpleCodec(CatacombsGatewayBlock::new);
    }

    public CatacombsGatewayBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CatacombsGatewayBlockEntity(pos, state);
    }

    @Override
    protected @NotNull VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

@Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (entity.canUsePortal(false)) {
            boolean lastKnownPortalPos = OddsNEnds.lastKnownPortalPos == entity.blockPosition();

            if(OddsNEnds.lastKnownPortalPos == null) {
                OddsNEnds.lastKnownPortalPos = entity.blockPosition();
            }

            if(level.dimension() == Level.OVERWORLD && !lastKnownPortalPos && portalFlag) {
                OddsNEnds.lastKnownPortalPos = entity.blockPosition();
            }

            if(OddsNEndsClient.gatewayFlag.isFalse()) {
                OddsNEndsClient.gatewayFlag = TriState.TRUE;
            }

            entity.setAsInsidePortal(this, pos);

            portalFlag = false;
        }
    }

    @Override
    public int getPortalTransitionTime(ServerLevel level, Entity entity) {
        return 50;
    }

    @Override
    public DimensionTransition getPortalDestination(ServerLevel level, Entity entity, BlockPos pos) {


        ResourceKey<Level> resourcekey = level.dimension() == OddUtil.CATACOMBS ? Level.OVERWORLD : OddUtil.CATACOMBS;
        ServerLevel serverlevel = level.getServer().getLevel(resourcekey);
        if (serverlevel == null) {
            return null;
        } else {
            BlockPos startPos = getPortalPos(OddsNEnds.lastKnownPortalPos, new BlockPos(0, 60, 0), serverlevel, !(level.dimension() == OddUtil.CATACOMBS));
            Vec3 getPos = new Vec3(startPos.getX() + 0.5, startPos.getY(), startPos.getZ() + 0.5);

            BlockState state = serverlevel.getBlockState(startPos.below());
            FluidState fluid = serverlevel.getFluidState(startPos.below());

            if(state.is(Blocks.LAVA) ) {
                Block turnLavaTo = fluid.isSource() ? Blocks.OBSIDIAN : Blocks.COBBLESTONE;
                serverlevel.setBlock(startPos, turnLavaTo.defaultBlockState(), 11);
                serverlevel.levelEvent(1501, pos, 0);
            } if(state.is(Blocks.WATER) && fluid.isSource()) {
                serverlevel.setBlock(startPos, Blocks.FROSTED_ICE.defaultBlockState(), 11);
            }

            portalFlag = true;

            return new DimensionTransition(serverlevel, getPos, entity.getDeltaMovement(), entity.getYRot(), entity.getXRot(), CatacombsGatewayBlock::playPortalSound);
        }
    }

    private static void playPortalSound(Entity entity) {
        OddsNEndsClient.gatewayFlag = TriState.DEFAULT;
        if (entity.level().isClientSide()) {
            Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forLocalAmbience(SoundEvents.PORTAL_TRAVEL, entity.getRandom().nextFloat() * 0.4F + 0.8F, 0.25F));
        }
    }

    private static BlockPos getPortalPos(BlockPos overworld, BlockPos catacombs, ServerLevel level, boolean toCatacombs) {
        BlockPos pos = !toCatacombs && level.getBlockState(overworld.above()).isSuffocating(level, overworld.above()) ? overworld : level.getSharedSpawnPos();

        if(!level.getBlockState(catacombs).isAir() || !level.getBlockState(catacombs.above()).isAir()) {
            level.setBlockAndUpdate(catacombs, Blocks.AIR.defaultBlockState());
            level.setBlockAndUpdate(catacombs.above(), Blocks.AIR.defaultBlockState());
        }

        return toCatacombs ? catacombs : overworld;
    }

//    @Override
//    public @NotNull ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
//        return ItemStack.EMPTY;
//    }

    @Override
    protected boolean canBeReplaced(BlockState state, Fluid fluid) {
        return false;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }
}