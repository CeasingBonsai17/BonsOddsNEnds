package net.bon.oddsnends.type.entities.block;

import net.bon.oddsnends.registries.OddBlockEntityTypes;
import net.bon.oddsnends.type.blocks.TrapSpawnerBlock;
import net.jadenxgamer.elysium_api.api.util.ElysiumTimeTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class TrapSpawnerBlockEntity {// extends BlockEntity {
//    public TrapSpawnerBlockEntity(BlockPos pos, BlockState blockState) {
//        super(OddBlockEntityTypes.TRAP_SPAWNER.get(), pos, blockState);
//    }
//
//    public static void serverTick(Level level, BlockPos pos, BlockState state, TrapSpawnerBlockEntity entity) {
//        ElysiumTimeTracker.IntervalTimer timer = ElysiumTimeTracker.createIntervalTimer(20, ElysiumTimeTracker.TimeSource.SERVER);
//
//        if(timer.check()) {
//            assert Minecraft.getInstance().player != null;
//            BlockPos playerPos = Minecraft.getInstance().player.blockPosition();
//
//            if(pos.closerThan(new Vec3i(playerPos.getX(), playerPos.getY(), playerPos.getZ()), 4)) {
//                Monster monster = state.getValue(TrapSpawnerBlock.TYPE).getMob(level);
//                monster.moveTo(pos.getX(), pos.getY() +1, pos.getZ());
//                monster.setBaby(false);
//
//                level.addFreshEntity(monster);
//            }
//        }
//    }
//
//    @Override
//    public boolean isValidBlockState(BlockState state) {
//        return state.hasProperty(TrapSpawnerBlock.TYPE);
//    }
}
