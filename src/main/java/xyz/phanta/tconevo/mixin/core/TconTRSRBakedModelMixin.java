package xyz.phanta.tconevo.mixin.core;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.block.model.IBakedModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import slimeknights.mantle.client.model.TRSRBakedModel;
import xyz.phanta.tconevo.client.handler.CustomModelRenderCoreHooks;

@Mixin(value = TRSRBakedModel.class, remap = false)
abstract class TconTRSRBakedModelMixin {
    // makes wrapped models (e.g. the items shown in-world on tool forges) use the quads on built-in models if available
    // in particular, we need this for our custom AvaritiaToolModel/AvaritiaMaterialModel to not show missing models
    // see also: TconModelHelperMixin
    @WrapOperation(
            method = "getQuads(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/EnumFacing;J)Ljava/util/List;",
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
