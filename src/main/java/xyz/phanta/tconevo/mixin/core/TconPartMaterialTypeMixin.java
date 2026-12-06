package xyz.phanta.tconevo.mixin.core;

import com.google.common.collect.ImmutableSet;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import slimeknights.tconstruct.library.traits.ITrait;

import java.util.Collection;

@Mixin(value = PartMaterialType.class, remap = false)
abstract class TconPartMaterialTypeMixin {
    // ensures that a tool material cannot have the same trait more than once
    @ModifyReturnValue(
            method = "getApplicableTraitsForMaterial(Lslimeknights/tconstruct/library/materials/Material;)Ljava/util/Collection;",
            at = @At("TAIL")
    )
    public Collection<ITrait> getApplicableTraitsForMaterial_return(final Collection<ITrait> original) {
        return ImmutableSet.copyOf(original); // note that copyOf maintains the original collection's order
    }
}
