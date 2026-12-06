package xyz.phanta.tconevo.mixin.core;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import slimeknights.tconstruct.smeltery.tileentity.TileHeatingStructure;
import xyz.phanta.tconevo.handler.MeltSpeedCoreHooks;

@Mixin(value = TileHeatingStructure.class, remap = false)
abstract class TconTileHeatingStructureMixin {
    // lets us modify the effective heat value of a fuel (only for incrementing progress and not the temp check!)
    @ModifyReturnValue(method = "heatSlot(I)I", at = @At("RETURN"))
    private int heatSlot(final int original) {
        return MeltSpeedCoreHooks.modifyMeltRate(original);
    }
}
