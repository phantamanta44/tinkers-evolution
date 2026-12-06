package xyz.phanta.tconevo.mixin.core;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import slimeknights.tconstruct.library.utils.ToolHelper;
import xyz.phanta.tconevo.handler.DamageCutoffCoreHooks;

@Mixin(value = ToolHelper.class, remap = false)
abstract class TconToolHelperMixin {
    // bypasses the damage cutoff calculation if disable-damage-cutoff is enabled
    @Inject(method = "calcCutoffDamage(FF)F", at = @At("HEAD"), cancellable = true)
    private static void calcCutoffDamage(final float damage, final float cutoff,
                                         final CallbackInfoReturnable<Float> cir) {
        if (DamageCutoffCoreHooks.shouldIgnoreCutoff()) {
            cir.setReturnValue(damage);
        }
    }
}
