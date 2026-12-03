package xyz.phanta.tconevo.util;

import com.google.common.collect.BiMap;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.oredict.OreDictionary;

import java.lang.reflect.Field;
import java.util.List;

public class CraftReflect {

    private static final BiMap<String, Fluid> masterFluidReference =
            getStaticFieldValue(FluidRegistry.class, "masterFluidReference");
    private static final BiMap<String, String> defaultFluidName =
            getStaticFieldValue(FluidRegistry.class, "defaultFluidName");
    private static final List<NonNullList<ItemStack>> idToStackUn =
            getStaticFieldValue(OreDictionary.class, "idToStackUn");

    @SuppressWarnings("unchecked")
    private static <T> T getStaticFieldValue(final Class<?> owner, final String name) {
        try {
            final Field field = owner.getDeclaredField(name);
            field.setAccessible(true);
            return (T) field.get(null);
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to initialize Forge reflection hacks!", e);
        }
    }

    public static void setFluidUniqueId(Fluid fluid, String fluidId) {
        String oldId = masterFluidReference.inverse().remove(fluid);
        if (oldId != null) {
            masterFluidReference.put(fluidId, fluid);
            if (oldId.equals(defaultFluidName.get(fluid.getName()))) {
                defaultFluidName.put(fluid.getName(), fluidId);
            }
        }
    }

    public static List<NonNullList<ItemStack>> getOreIdToStackMapping() {
        return idToStackUn;
    }

}
