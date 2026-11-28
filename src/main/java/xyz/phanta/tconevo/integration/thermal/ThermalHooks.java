package xyz.phanta.tconevo.integration.thermal;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Optional;

public abstract class ThermalHooks implements IntegrationHooks {

    public static final String MOD_ID = "thermalexpansion";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static ThermalHooks INSTANCE = new Noop();

    public abstract Optional<ItemStack> getItemFluxCapacitor(int tier);

    public abstract void addCrucibleRecipe(int energy, ItemStack input, FluidStack output);

    public static class Noop extends ThermalHooks {

        @Override
        public Optional<ItemStack> getItemFluxCapacitor(int tier) {
            return Optional.empty();
        }

        @Override
        public void addCrucibleRecipe(int energy, ItemStack input, FluidStack output) {
            // NO-OP
        }

    }

}
