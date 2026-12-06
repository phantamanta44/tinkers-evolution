package xyz.phanta.tconevo.integration.avaritia.client;

import codechicken.lib.render.item.CCRenderItem;
import codechicken.lib.render.item.IItemRenderer;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import morph.avaritia.client.render.item.WrappedItemRenderer;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import net.minecraftforge.client.model.SimpleModelState;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.common.model.TRSRTransformation;
import org.apache.commons.lang3.tuple.Pair;
import org.jspecify.annotations.Nullable;
import slimeknights.mantle.client.model.BakedWrapper;
import slimeknights.tconstruct.library.client.model.BakedMaterialModel;
import slimeknights.tconstruct.library.client.model.BakedToolModel;
import slimeknights.tconstruct.library.client.model.BakedToolModelOverride;
import slimeknights.tconstruct.library.client.model.MaterialModel;
import slimeknights.tconstruct.library.client.model.ModifierModel;
import slimeknights.tconstruct.library.client.model.ToolModel;
import slimeknights.tconstruct.library.client.model.format.AmmoPosition;
import slimeknights.tconstruct.library.client.model.format.ToolModelOverride;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import slimeknights.tconstruct.library.tinkering.TinkersItem;
import slimeknights.tconstruct.library.tools.IToolPart;
import slimeknights.tconstruct.library.utils.ToolHelper;
import xyz.phanta.tconevo.client.util.CodeChickenModel;
import xyz.phanta.tconevo.client.util.DelegateModelCache;
import xyz.phanta.tconevo.client.util.DelegatingModel;
import xyz.phanta.tconevo.client.util.ItemModelCacheKey;
import xyz.phanta.tconevo.client.util.TconReflectClient;
import xyz.phanta.tconevo.util.ToolUtils;

import javax.vecmath.Matrix4f;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

public class AvaritiaToolModel extends ToolModel {

    public AvaritiaToolModel(ImmutableList<ResourceLocation> defaultTextures,
                             List<MaterialModel> parts,
                             List<MaterialModel> brokenPartBlocks,
                             Float[] layerRotations,
                             ModifierModel modifiers,
                             ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms,
                             ImmutableList<ToolModelOverride> overrides, AmmoPosition ammoPosition) {
        super(defaultTextures, parts, brokenPartBlocks, layerRotations, modifiers, transforms, overrides, ammoPosition);
    }

    @Override
    public IBakedModel bake(IModelState state, VertexFormat format, Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        IBakedModel delegate = super.bake(state, format, bakedTextureGetter);
        return new BakedAvaritiaToolModel(delegate, delegate instanceof BakedToolModel
                ? new SimpleModelState(TconReflectClient.getTransforms((BakedToolModel) delegate)) : state);
    }

    private static class BakedAvaritiaToolModel extends BakedWrapper.Perspective
            implements DelegatingModel<ItemModelCacheKey, BakedAvaritiaToolModel>, IItemRenderer, CodeChickenModel {

        private final IBakedModel delegateModel;
        private final IModelState state;
        private final DelegateModelCache<ItemModelCacheKey, BakedAvaritiaToolModel> delegateCache;
        @Nullable
        private PartRenderer cachedPartRenderer = null;

        public BakedAvaritiaToolModel(IBakedModel parent, IModelState state) {
            super(parent, PerspectiveMapWrapper.getTransforms(state));
            this.delegateModel = parent;
            this.state = state;
            this.delegateCache = new ToolModelCache(this);
        }

        private BakedAvaritiaToolModel(IBakedModel delegateModel, IBakedModel parent, IModelState state,
                                       DelegateModelCache<ItemModelCacheKey, BakedAvaritiaToolModel> delegateCache) {
            super(parent, PerspectiveMapWrapper.getTransforms(state));
            this.delegateModel = delegateModel;
            this.state = state;
            this.delegateCache = delegateCache;
        }

        @Override
        public IBakedModel getParentModel() {
            return delegateModel;
        }

        @Override
        public boolean isBuiltInRenderer() {
            return true;
        }

        @Override
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
            CCRenderItem.notifyTransform(cameraTransformType);
            return super.handlePerspective(cameraTransformType);
        }

        @Override
        public IModelState getTransforms() {
            return state;
        }

        private PartRenderer getPartRenderer(ItemStack stack) {
            if (cachedPartRenderer == null) {
                cachedPartRenderer = delegateModel instanceof BakedToolModel
                        ? new ToolPartRenderer((BakedToolModel) delegateModel, stack)
                        : new PartRenderer.Noop();
            }
            return cachedPartRenderer;
        }

        @Override
        public void renderItem(ItemStack stack, ItemCameraTransforms.TransformType transformType) {
            PartRenderer partRenderer = getPartRenderer(stack);
            partRenderer.renderUnderlays(transformType);
            WrappedItemRenderer.renderModel(parent, stack);
            partRenderer.renderOverlays(transformType);
        }

        @Override
        public ItemOverrideList getOverrides() {
            return delegateCache;
        }

        @Override
        public BakedAvaritiaToolModel wrapDelegate(ItemModelCacheKey delegateKey) {
            IBakedModel delegateModel = delegateKey.getModel();
            if (delegateModel instanceof BakedToolModel) {
                ItemStack stack = delegateKey.getStack();
                if (stack != null) {
                    return new BakedAvaritiaToolModel(delegateModel, delegateModel.getOverrides()
                            .handleItemState(delegateModel, stack, delegateCache.getCachedWorld(), delegateCache.getCachedEntity()),
                            new SimpleModelState(TconReflectClient.getTransforms((BakedToolModel) delegateModel)), delegateCache);
                }
            }
            return new BakedAvaritiaToolModel(delegateModel, delegateModel, state, delegateCache);
        }

        private static class ToolModelCache extends DelegateModelCache<ItemModelCacheKey, BakedAvaritiaToolModel> {

            public ToolModelCache(BakedAvaritiaToolModel rootModel) {
                super(rootModel);
            }

            @Override
            protected ItemModelCacheKey extractDelegateKey(IBakedModel parent, ItemStack stack,
                                                           @Nullable World world, @Nullable EntityLivingBase entity) {
                // we can't directly get the parent override because it "bakes" the composite model into a single collection...
                // ...of quads, whereas we want to grab the actual composite model so we can extract the parts
                // tcon model code does this ridiculous thing where it iterates over the overrides and keeps a variable tracking...
                // ...the last override that matched. this is equivalent to simply iterating in reverse, so we'll do that instead
                for (BakedToolModelOverride override : TconReflectClient.getOverrides((BakedToolModel) parent).reverse()) {
                    if (override.matches(stack, world, entity)) {
                        return new ItemModelCacheKey(override.bakedToolModel, stack);
                    }
                }
                return new ItemModelCacheKey(parent, stack);
            }

        }

        private interface PartRenderer {

            void renderUnderlays(ItemCameraTransforms.TransformType transType);

            void renderOverlays(ItemCameraTransforms.TransformType transType);

            class Noop implements PartRenderer {

                @Override
                public void renderUnderlays(ItemCameraTransforms.TransformType transType) {
                    // NO-OP
                }

                @Override
                public void renderOverlays(ItemCameraTransforms.TransformType transType) {
                    // NO-OP
                }

            }

        }

        private static class ToolPartRenderer implements PartRenderer {

            private final List<Material> materials;
            private final int renderPartCount;
            private final AvaritiaMaterialModel.BakedAvaritiaMaterialModel[] renderablePartModels;
            private final ItemStack[] partStacks;

            ToolPartRenderer(BakedToolModel baseModel, ItemStack stack) {
                this.materials = ToolUtils.getToolMaterials(stack);
                BakedMaterialModel[] parts = TconReflectClient.getParts(baseModel);
                this.renderPartCount = Math.min(parts.length, materials.size());
                this.renderablePartModels = new AvaritiaMaterialModel.BakedAvaritiaMaterialModel[renderPartCount];
                this.partStacks = new ItemStack[renderPartCount];
                if (ToolHelper.isBroken(stack)) {
                    BakedMaterialModel[] brokenParts = TconReflectClient.getBrokenParts(baseModel);
                    for (int i = 0; i < renderPartCount; i++) {
                        BakedMaterialModel part = brokenParts[i];
                        if (part == null) {
                            part = parts[i];
                        }
                        IBakedModel matModel = part.getModelByIdentifier(materials.get(i).identifier);
                        if (matModel instanceof AvaritiaMaterialModel.BakedAvaritiaMaterialModel) {
                            renderablePartModels[i] = (AvaritiaMaterialModel.BakedAvaritiaMaterialModel) matModel;
                        }
                    }
                } else {
                    for (int i = 0; i < renderPartCount; i++) {
                        IBakedModel matModel = parts[i].getModelByIdentifier(materials.get(i).identifier);
                        if (matModel instanceof AvaritiaMaterialModel.BakedAvaritiaMaterialModel) {
                            renderablePartModels[i] = (AvaritiaMaterialModel.BakedAvaritiaMaterialModel) matModel;
                        }
                    }
                }
                if (stack.getItem() instanceof TinkersItem) {
                    List<PartMaterialType> partItemTypes = ((TinkersItem) stack.getItem()).getRequiredComponents();
                    for (int i = 0; i < renderPartCount; i++) {
                        // no need to spend time making a part stack for a part that never gets rendered
                        if (renderablePartModels[i] != null) {
                            Set<IToolPart> partItems = partItemTypes.get(i).getPossibleParts();
                            if (partItems.isEmpty()) {
                                partStacks[i] = ItemStack.EMPTY;
                            } else {
                                partStacks[i] = partItems.iterator().next().getItemstackWithMaterial(materials.get(i));
                            }
                        }
                    }
                } else {
                    Arrays.fill(partStacks, ItemStack.EMPTY);
                }
            }

            @Override
            public void renderUnderlays(ItemCameraTransforms.TransformType transType) {
                for (int i = 0; i < renderPartCount; i++) {
                    if (renderablePartModels[i] != null) {
                        renderablePartModels[i].renderUnderlay(partStacks[i], transType, materials.get(i));
                    }
                }
            }

            @Override
            public void renderOverlays(ItemCameraTransforms.TransformType transType) {
                for (int i = 0; i < renderPartCount; i++) {
                    if (renderablePartModels[i] != null) {
                        renderablePartModels[i].renderOverlay(partStacks[i], transType, materials.get(i));
                    }
                }
            }

        }

    }

}
