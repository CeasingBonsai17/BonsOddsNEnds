package net.bon.oddsnends.mixins;

import com.mojang.datafixers.types.Type;
import net.bon.oddsnends.OddsNEnds;
import net.bon.oddsnends.registries.BountifulFaresCompat;
import net.bon.oddsnends.registries.OddBlocks;
import net.hecco.bountifulfares.registry.content.BFBlockEntities;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.fml.ModList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Set;

@Mixin(BlockEntityType.class)
public class BlockEntityTypeMixin {


    @Inject(
            method = "isValid",
            at = @At(value = "HEAD"),
            cancellable = true
    )
    private void oddsnends$isValid(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (BlockEntityType.SIGN.equals(this) && (state.getBlock() instanceof SignBlock ||
                        state.getBlock() instanceof WallSignBlock)) {
            cir.setReturnValue(true);
        }
        if (BlockEntityType.HANGING_SIGN.equals(this) && (state.getBlock() instanceof CeilingHangingSignBlock ||
                        state.getBlock() instanceof WallHangingSignBlock)) {
            cir.setReturnValue(true);
        }
        if (BlockEntityType.BRUSHABLE_BLOCK.equals(this) && (state.is(OddBlocks.SUSPICIOUS_QUARTZ_SAND))) {
            cir.setReturnValue(true);
        }

        //temporary

        if(ModList.get().isLoaded("bountifulfares") && !ModList.get().getModFileById("bountifulfares").versionString().equals("3.1.0")) {
            if(state.is(BuiltInRegistries.BLOCK.get(OddsNEnds.id("ciderine_trellis")))) {
                cir.setReturnValue(true);
            }
        }

        if(ModList.get().isLoaded("farmersdelight")) {
            if(state.is(BuiltInRegistries.BLOCK.get(OddsNEnds.id("ciderine_cabinet")))) {
                cir.setReturnValue(true);
            }
        }
    }
}
