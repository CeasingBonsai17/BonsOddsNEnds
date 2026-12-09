package net.bon.oddsnends.type.entities.block;

import net.bon.oddsnends.registries.OddBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class CatacombsGatewayBlockEntity extends BlockEntity {
    private final BlockPos thisPos;

    public CatacombsGatewayBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);

        this.thisPos = pos;
    }

    public CatacombsGatewayBlockEntity(BlockPos pos, BlockState state) {
        this(OddBlockEntityTypes.CATACOMBS_GATEWAY.get(), pos, state);
    }

    public boolean shouldRenderFace(Direction face, CatacombsGatewayBlockEntity entity) {
        assert level != null;
        return face == entity.getBlockState().getValue(BlockStateProperties.HORIZONTAL_FACING);
    }

    @Override
    public boolean isValidBlockState(BlockState state) {
        return state.hasProperty(BlockStateProperties.HORIZONTAL_FACING);
    }
}