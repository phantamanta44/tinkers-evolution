package xyz.phanta.tconevo.mixin.core;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.traits.ITrait;
import xyz.phanta.tconevo.handler.MaterialPropertyCoreHooks;

@Mixin(value = Material.class, remap = false)
abstract class TconMaterialMixin {
    // captures traits added to materials so we can copy them onto an overriding material
    @WrapOperation(
            method = "addTrait(Lslimeknights/tconstruct/library/traits/ITrait;Ljava/lang/String;)Lslimeknights/tconstruct/library/materials/Material;",
            at = @At(
                    value = "INVOKE",
                    target = "Lslimeknights/tconstruct/library/TinkerRegistry;checkMaterialTrait(Lslimeknights/tconstruct/library/materials/Material;" +
                            "Lslimeknights/tconstruct/library/traits/ITrait;Ljava/lang/String;)Z"
            )
    )
    public boolean addTrait_checkMaterialTrait(final Material material, final ITrait trait, final String stats,
                                               final Operation<Boolean> original) {
        MaterialPropertyCoreHooks.addTrait(material, trait, stats);
        return original.call(material, trait, stats);
    }
}
