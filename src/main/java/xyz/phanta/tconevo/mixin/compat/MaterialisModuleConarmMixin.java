package xyz.phanta.tconevo.mixin.compat;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import slimeknights.tconstruct.library.materials.ExtraMaterialStats;
import slimeknights.tconstruct.library.materials.HandleMaterialStats;
import slimeknights.tconstruct.library.materials.HeadMaterialStats;
import slimeknights.tconstruct.library.materials.Material;

@Pseudo
@Mixin(targets = "com.rcx.materialis.modules.ModuleConarm", remap = false)
abstract class MaterialisModuleConarmMixin {
    // fixes a crash when materialis materials are overridden by tconevo while conarm is installed
    // see https://github.com/RCXcrafter/Materialis/issues/8
    @SuppressWarnings("LocalMayBeArgsOnly")
    @Inject(
            method = "generateArmorStats(Lslimeknights/tconstruct/library/materials/Material;F)V",
            at = @At(value = "MIXINEXTRAS:EXPRESSION", shift = At.Shift.AFTER),
            cancellable = true
    )
    @Definition(id = "ExtraMaterialStats", type = ExtraMaterialStats.class)
    @Definition(
            id = "getStats",
            method = "Lslimeknights/tconstruct/library/materials/Material;getStats(Ljava/lang/String;)" +
                    "Lslimeknights/tconstruct/library/materials/IMaterialStats;"
    )
    @Expression("? = (ExtraMaterialStats) ?.getStats('extra')")
    private static void generateArmorStats(final Material material, final float toughness, final CallbackInfo ci,
                                           @Local final @Nullable HeadMaterialStats head,
                                           @Local final @Nullable HandleMaterialStats handle,
                                           @Local final @Nullable ExtraMaterialStats extra) {
        if (head == null || handle == null || extra == null) {
            ci.cancel();
        }
    }
}
