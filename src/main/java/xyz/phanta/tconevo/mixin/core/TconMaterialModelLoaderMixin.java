package xyz.phanta.tconevo.mixin.core;

import com.google.common.collect.ImmutableList;
import net.minecraft.util.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import slimeknights.tconstruct.library.client.model.MaterialModel;
import slimeknights.tconstruct.library.client.model.MaterialModelLoader;
import xyz.phanta.tconevo.client.handler.CustomModelRenderCoreHooks;

// completely replaces tcon material models (for tool parts and as submodels of tools) with our own custom ones
@Mixin(value = MaterialModelLoader.class, remap = false)
abstract class TconMaterialModelLoaderMixin {
    @SuppressWarnings({"MixinAnnotationTarget", "UnresolvedMixinReference"})
    @Redirect(
            method = "loadModel(Lnet/minecraft/util/ResourceLocation;)Lnet/minecraftforge/client/model/IModel;",
            at = @At(
                    value = "NEW",
                    target = "(Lcom/google/common/collect/ImmutableList;)Lslimeknights/tconstruct/library/client/model/MaterialModel;"
            ),
            require = 0 // not actually used in the default material model loader, but we'll check just in case
    )
    public MaterialModel loadModel_MaterialModel(final ImmutableList<ResourceLocation> textures) {
        return CustomModelRenderCoreHooks.createMaterialModel(textures, true);
    }

    @Redirect(
            method = "loadModel(Lnet/minecraft/util/ResourceLocation;)Lnet/minecraftforge/client/model/IModel;",
            at = @At(
                    value = "NEW",
                    target = "(Lcom/google/common/collect/ImmutableList;II)Lslimeknights/tconstruct/library/client/model/MaterialModel;"
            ),
            require = 0 // in case some other mod rewrites it to a different override
    )
    public MaterialModel loadModel_MaterialModel(final ImmutableList<ResourceLocation> textures,
                                                 final int offsetX, final int offsetY) {
        return CustomModelRenderCoreHooks.createMaterialModel(textures, offsetX, offsetY, true);
    }
}
