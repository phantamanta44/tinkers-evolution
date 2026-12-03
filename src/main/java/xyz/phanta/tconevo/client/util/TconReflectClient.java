package xyz.phanta.tconevo.client.util;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.common.model.TRSRTransformation;
import slimeknights.mantle.client.book.data.element.TextData;
import slimeknights.mantle.client.model.BakedWrapper;
import slimeknights.tconstruct.library.book.content.ContentListing;
import slimeknights.tconstruct.library.client.model.BakedMaterialModel;
import slimeknights.tconstruct.library.client.model.BakedToolModel;
import slimeknights.tconstruct.library.client.model.BakedToolModelOverride;

import java.lang.reflect.Field;
import java.util.List;

public class TconReflectClient {

    private static final Field fContentListing_entries = getField(ContentListing.class, "entries");
    private static final Field fBakedToolModel_parts = getField(BakedToolModel.class, "parts");
    private static final Field fBakedToolModel_brokenParts = getField(BakedToolModel.class, "brokenParts");
    private static final Field fBakedToolModel_overrides = getField(BakedToolModel.class, "overrides");
    private static final Field fBakedToolModel_transforms = getField(BakedToolModel.class, "transforms");
    private static final Field fBakedWrapper$Perspective_transforms = getField(BakedWrapper.Perspective.class, "transforms");

    private static Field getField(final Class<?> owner, final String name) {
        try {
            final Field field = owner.getDeclaredField(name);
            field.setAccessible(true);
            return field;
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to set up Tinkers' Construct reflection hacks!", e);
        }
    }

    @SuppressWarnings("unchecked")
    public static List<TextData> getEntries(ContentListing listing) {
        try {
            return (List<TextData>) fContentListing_entries.get(listing);
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to reflect TCon field: " + fContentListing_entries, e);
        }
    }

    public static BakedMaterialModel[] getParts(BakedToolModel model) {
        try {
            return (BakedMaterialModel[]) fBakedToolModel_parts.get(model);
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to reflect TCon field: " + fBakedToolModel_parts, e);
        }
    }

    public static BakedMaterialModel[] getBrokenParts(BakedToolModel model) {
        try {
            return (BakedMaterialModel[]) fBakedToolModel_brokenParts.get(model);
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to reflect TCon field: " + fBakedToolModel_brokenParts, e);
        }
    }

    @SuppressWarnings("unchecked")
    public static ImmutableList<BakedToolModelOverride> getOverrides(BakedToolModel model) {
        try {
            return (ImmutableList<BakedToolModelOverride>) fBakedToolModel_overrides.get(model);
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to reflect TCon field: " + fBakedToolModel_overrides, e);
        }
    }

    @SuppressWarnings("unchecked")
    public static ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> getTransforms(BakedToolModel model) {
        try {
            return (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>) fBakedToolModel_transforms.get(model);
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to reflect TCon field: " + fBakedToolModel_transforms, e);
        }
    }

    @SuppressWarnings("unchecked")
    public static ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> getTransforms(BakedWrapper.Perspective model) {
        try {
            return (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>) fBakedWrapper$Perspective_transforms.get(model);
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to reflect TCon field: " + fBakedWrapper$Perspective_transforms, e);
        }
    }

}
