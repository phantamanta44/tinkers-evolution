package xyz.phanta.tconevo.mixin.core;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.materials.Material;
import xyz.phanta.tconevo.handler.MaterialPropertyCoreHooks;

@Mixin(value = TinkerRegistry.class, remap = false)
abstract class TconTinkerRegistryMixin {
    // captures duplicate material registrations so we can quietly override them instead of throwing an annoying error
    @Inject(
            method = "addMaterial(Lslimeknights/tconstruct/library/materials/Material;)V",
            slice = @Slice(
                    from = @At("MIXINEXTRAS:EXPRESSION")
            ),
            at = @At(
                    value = "INVOKE",
                    target = "Lslimeknights/tconstruct/library/TinkerRegistry;error(Ljava/lang/String;[Ljava/lang/Object;)V",
                    ordinal = 0
            ),
            cancellable = true
    )
    @Definition(id = "materials", field = "Lslimeknights/tconstruct/library/TinkerRegistry;materials:Ljava/util/Map;")
    @Definition(id = "containsKey", method = "Ljava/util/Map;containsKey(Ljava/lang/Object;)Z")
    @Expression("materials.containsKey(?)")
    private static void addMaterial_error(final Material material, final CallbackInfo ci) {
        if (MaterialPropertyCoreHooks.handleDuplicateMaterial(material)) {
            ci.cancel();
        }
    }
}
