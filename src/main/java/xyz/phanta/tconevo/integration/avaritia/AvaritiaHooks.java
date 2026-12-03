package xyz.phanta.tconevo.integration.avaritia;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.jspecify.annotations.Nullable;
import slimeknights.tconstruct.library.client.model.MaterialModel;
import slimeknights.tconstruct.library.client.model.ModifierModel;
import slimeknights.tconstruct.library.client.model.ToolModel;
import slimeknights.tconstruct.library.client.model.format.AmmoPosition;
import slimeknights.tconstruct.library.client.model.format.ToolModelOverride;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.List;
import java.util.Optional;

public abstract class AvaritiaHooks implements IntegrationHooks {

    public static final String MOD_ID = "avaritia";

    @Inject(value = MOD_ID, sided = true)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static AvaritiaHooks INSTANCE = new Noop();

    public abstract Optional<ItemStack> getItemNeutronPile();

    public abstract String formatRainbowText(String text);

    @SideOnly(Side.CLIENT)
    @Nullable
    public MaterialModel createCustomMaterialModel(ImmutableList<ResourceLocation> textures, int offsetX, int offsetY, boolean renderHalo) {
        return null;
    }

    @SideOnly(Side.CLIENT)
    @Nullable
    public ToolModel createCustomToolModel(ImmutableList<ResourceLocation> defaultTextures,
                                            List<MaterialModel> parts, List<MaterialModel> brokenParts,
                                            Float[] layerRotations, ModifierModel modifiers,
                                            ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms,
                                            ImmutableList<ToolModelOverride> overrides, AmmoPosition ammoPosition) {
        return null;
    }

    public static class Noop extends AvaritiaHooks {

        @Override
        public Optional<ItemStack> getItemNeutronPile() {
            return Optional.empty();
        }

        @Override
        public String formatRainbowText(String text) {
            return TextFormatting.AQUA + text;
        }

    }

}
