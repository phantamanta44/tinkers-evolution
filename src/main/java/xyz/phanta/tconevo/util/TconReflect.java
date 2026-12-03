package xyz.phanta.tconevo.util;

import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.ModContainer;
import org.jspecify.annotations.Nullable;
import slimeknights.mantle.util.RecipeMatch;
import slimeknights.mantle.util.RecipeMatchRegistry;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.smeltery.AlloyRecipe;
import slimeknights.tconstruct.library.smeltery.ICastingRecipe;
import slimeknights.tconstruct.library.smeltery.MeltingRecipe;
import slimeknights.tconstruct.library.tinkering.Category;
import slimeknights.tconstruct.library.tinkering.TinkersItem;
import slimeknights.tconstruct.library.traits.ITrait;
import xyz.phanta.tconevo.TconEvoMod;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class TconReflect {

    private static final Map<String, ModContainer> materialRegisteredByMod = getFieldValue(TinkerRegistry.class, "materialRegisteredByMod");
    private static final Map<String, Map<String, ModContainer>> statRegisteredByMod = getFieldValue(TinkerRegistry.class, "statRegisteredByMod");
    private static final Map<String, Map<String, ModContainer>> traitRegisteredByMod = getFieldValue(TinkerRegistry.class, "traitRegisteredByMod");
    private static final Map<String, Material> materials = getFieldValue(TinkerRegistry.class, "materials");
    private static final List<MeltingRecipe> meltingRegistry = getFieldValue(TinkerRegistry.class, "meltingRegistry");
    private static final List<ICastingRecipe> tableCastRegistry = getFieldValue(TinkerRegistry.class, "tableCastRegistry");
    private static final List<ICastingRecipe> basinCastRegistry = getFieldValue(TinkerRegistry.class, "basinCastRegistry");
    private static final List<AlloyRecipe> alloyRegistry = getFieldValue(TinkerRegistry.class, "alloyRegistry");
    private static final Set<String> cancelledMaterials = getFieldValue(TinkerRegistry.class, "cancelledMaterials");

    private static final Field fRecipeMatchRecipe_items = getField(RecipeMatchRegistry.class, "items");
    private static final Field fOredict_oredictEntry = getField(RecipeMatch.Oredict.class, "oredictEntry");
    private static final Field fMaterial_traits = getField(Material.class, "traits");

    private static final Method mTinkersItem_getCategories = getMethod(TinkersItem.class, "getCategories");

    @SuppressWarnings("unchecked")
    private static <T> T getFieldValue(final Class<?> owner, final String name) {
        final Field field = getField(owner, name);
        try {
            return (T) field.get(null);
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to read TCon field: " + field, e);
        }
    }

    private static Field getField(final Class<?> owner, final String name) {
        try {
            final Field field = owner.getDeclaredField(name);
            field.setAccessible(true);
            return field;
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to reflect TCon field: " + name, e);
        }
    }

    private static Method getMethod(final Class<?> owner, final String name) {
        try {
            final Method method = owner.getDeclaredMethod(name);
            method.setAccessible(true);
            return method;
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to reflect TCon method: " + name, e);
        }
    }

    public static void overrideMaterialOwnerMod(Material material, Object modObj) {
        materialRegisteredByMod.put(material.identifier, FMLCommonHandler.instance().findContainerFor(modObj));
    }

    @Nullable
    public static ModContainer getStatOwnerMod(Material material, String statKey) {
        Map<String, ModContainer> statOwners = statRegisteredByMod.get(material.identifier);
        return statOwners != null ? statOwners.get(statKey) : null;
    }

    public static void overrideStatOwnerMod(Material material, String statKey, ModContainer modCont) {
        statRegisteredByMod.computeIfAbsent(material.identifier, k -> new HashMap<>()).put(statKey, modCont);
    }

    @Nullable
    public static ModContainer getTraitOwnerMod(Material material, ITrait trait) {
        Map<String, ModContainer> traitOwners = traitRegisteredByMod.get(material.identifier);
        return traitOwners != null ? traitOwners.get(trait.getIdentifier()) : null;
    }

    public static void overrideTraitOwnerMod(Material material, ITrait trait, ModContainer modCont) {
        traitRegisteredByMod.computeIfAbsent(material.identifier, k -> new HashMap<>())
                .put(trait.getIdentifier(), modCont);
    }

    public static void prioritizeMaterial(Material material) {
        if (materials instanceof LinkedHashMap) {
            JReflect.moveLinkedHashMapEntryToFront((LinkedHashMap<String, Material>) materials, material.identifier);
        } else if (materials instanceof Object2ObjectLinkedOpenHashMap) { // tinkers' antique uses this instead
            ((Object2ObjectLinkedOpenHashMap<String, Material>) materials).getAndMoveToFirst(material.identifier);
        } else {
            TconEvoMod.LOGGER.warn("Material priority hack failed! Material registry is: {}",
                    materials.getClass().getCanonicalName());
        }
    }

    public static void removeMaterial(String identifier) {
        materials.remove(identifier);
    }

    public static void uncancelMaterial(String identifier) {
        cancelledMaterials.remove(identifier);
    }

    public static ListIterator<MeltingRecipe> iterateMeltingRecipes() {
        return meltingRegistry.listIterator();
    }

    public static ListIterator<ICastingRecipe> iterateTableCastRecipes() {
        return tableCastRegistry.listIterator();
    }

    public static ListIterator<ICastingRecipe> iterateBasinCastRecipes() {
        return basinCastRegistry.listIterator();
    }

    public static ListIterator<AlloyRecipe> iterateAlloyRecipes() {
        return alloyRegistry.listIterator();
    }

    @SuppressWarnings("unchecked")
    public static PriorityQueue<RecipeMatch> getItems(RecipeMatchRegistry recipeRegistry) {
        try {
            return (PriorityQueue<RecipeMatch>) fRecipeMatchRecipe_items.get(recipeRegistry);
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to read TCon field: " + fRecipeMatchRecipe_items, e);
        }
    }

    @SuppressWarnings("unchecked")
    public static List<ItemStack> getOreEntries(RecipeMatch.Oredict recipeMatch) {
        try {
            return (List<ItemStack>) fOredict_oredictEntry.get(recipeMatch);
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to read TCon field: " + fOredict_oredictEntry, e);
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<String, List<ITrait>> getTraits(Material material) {
        try {
            return (Map<String, List<ITrait>>) fMaterial_traits.get(material);
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to read TCon field: " + fMaterial_traits, e);
        }
    }

    public static Category[] getCategories(TinkersItem item) {
        try {
            return (Category[]) mTinkersItem_getCategories.invoke(item);
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to invoke TCon method: " + mTinkersItem_getCategories, e);
        }
    }

}
