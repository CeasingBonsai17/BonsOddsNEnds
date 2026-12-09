package net.bon.oddsnends.mixins;

import net.bon.oddsnends.resourcykeys.OddUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BedBlock.class)
public class BedBlockEntityMixin {



    @Inject(
            method = "useWithoutItem",
            at = @At(value = "HEAD"),
            cancellable = true
    )
    private void noSleep(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult, CallbackInfoReturnable<InteractionResult> cir) {
        String message = "block.oddsnends.bed.catacombs_" + level.random.nextIntBetweenInclusive(0, 9);

        if (level.dimension() == OddUtil.CATACOMBS) {
            player.displayClientMessage(Component.translatable("block.oddsnends.bed.no_sleep", Component.translatable(message)), true);
            cir.setReturnValue(InteractionResult.SUCCESS);
        }
    }
}