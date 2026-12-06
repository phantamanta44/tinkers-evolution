package xyz.phanta.tconevo.mixin.core;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.block.model.IBakedModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import slimeknights.tconstruct.library.client.model.ModelHelper;
import xyz.phanta.tconevo.client.handler.CustomModelRenderCoreHooks;

@Mixin(value = ModelHelper.class, remap = false)
public class TconModelHelperMixin {
    // makes baked composite models (e.g. tool forge block models) use the quads on built-in models if available
    // in particular, we need this for our custom AvaritiaToolModel/AvaritiaMaterialModel to not show missing models
    // see also: TconTRSRBakedModelMixin
    @WrapOperation(
            method = "getBakedModelForItem(Lnet/minecraft/item/ItemStack;Lnet/minecraft/world/World;Lnet/minecraft/entity/EntityLivingBase;)" +
                    "Lnet/minecraft/client/renderer/block/model/IBakedModel;",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/block/model/IBakedModel;isBuiltInRenderer()Z"
            )
    )
    private static boolean getBakedModelForItem_isBuiltInRenderer(final IBakedModel instance,
                                                                  final Operation<Boolean> original) {
        return original.call(instance) && !CustomModelRenderCoreHooks.shouldRenderBuiltInAsQuads(instance);
    }
}
