package xyz.phanta.tconevo.mixin.core;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.model.TRSRTransformation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import slimeknights.tconstruct.library.client.model.MaterialModel;
import slimeknights.tconstruct.library.client.model.ModifierModel;
import slimeknights.tconstruct.library.client.model.ToolModel;
import slimeknights.tconstruct.library.client.model.ToolModelLoader;
import slimeknights.tconstruct.library.client.model.format.AmmoPosition;
import slimeknights.tconstruct.library.client.model.format.ToolModelOverride;
import xyz.phanta.tconevo.client.handler.CustomModelRenderCoreHooks;

import java.util.List;

// completely replaces tcon tool models with our own custom ones
@Mixin(value = ToolModelLoader.class, remap = false)
abstract class TconToolModelLoaderMixin {
    @Redirect(
            method = "loadModel(Lnet/minecraft/util/ResourceLocation;)Lnet/minecraftforge/client/model/IModel;",
            at = @At(
                    value = "NEW",
                    target = "(Lcom/google/common/collect/ImmutableList;)Lslimeknights/tconstruct/library/client/model/MaterialModel;"
            ),
            require = 0 // in case some other mod rewrites it to a different override
    )
    public MaterialModel loadModel_MaterialModel(final ImmutableList<ResourceLocation> textures) {
        return CustomModelRenderCoreHooks.createMaterialModel(textures, false);
    }

    @SuppressWarnings({"MixinAnnotationTarget", "UnresolvedMixinReference"})
    @Redirect(
            method = "loadModel(Lnet/minecraft/util/ResourceLocation;)Lnet/minecraftforge/client/model/IModel;",
            at = @At(
                    value = "NEW",
                    target = "(Lcom/google/common/collect/ImmutableList;II)Lslimeknights/tconstruct/library/client/model/MaterialModel;"
            ),
            require = 0 // not actually used in the default tool model loader, but we'll check just in case
    )
    public MaterialModel loadModel_MaterialModel(final ImmutableList<ResourceLocation> textures,
                                                 final int offsetX, final int offsetY) {
        return CustomModelRenderCoreHooks.createMaterialModel(textures, offsetX, offsetY, false);
    }

    @Redirect(
            method = "loadModel(Lnet/minecraft/util/ResourceLocation;)Lnet/minecraftforge/client/model/IModel;",
            at = @At(
                    value = "NEW",
                    target = "(Lcom/google/common/collect/ImmutableList;Ljava/util/List;Ljava/util/List;[Ljava/lang/Float;" +
                            "Lslimeknights/tconstruct/library/client/model/ModifierModel;Lcom/google/common/collect/ImmutableMap;" +
                            "Lcom/google/common/collect/ImmutableList;Lslimeknights/tconstruct/library/client/model/format/AmmoPosition;)" +
                            "Lslimeknights/tconstruct/library/client/model/ToolModel;" // good lord
            ),
            require = 0 // in case some other mod is overwriting tool models (in which case we just don't use ours)
    )
    public ToolModel loadModel_ToolModel(final ImmutableList<ResourceLocation> defaultTextures,
                                         final List<MaterialModel> parts, final List<MaterialModel> brokenPartBlocks,
                                         final Float[] layerRotations, final ModifierModel modifiers,
                                         final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms,
                                         final ImmutableList<ToolModelOverride> overrides,
                                         final AmmoPosition ammoPosition) {
        return CustomModelRenderCoreHooks.createToolModel(
                defaultTextures, parts, brokenPartBlocks, layerRotations, modifiers, transforms, overrides, ammoPosition);
    }
}
