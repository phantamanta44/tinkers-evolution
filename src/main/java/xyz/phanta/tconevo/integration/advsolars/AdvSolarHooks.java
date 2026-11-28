package xyz.phanta.tconevo.integration.advsolars;

import net.minecraft.item.ItemStack;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Optional;

public abstract class AdvSolarHooks implements IntegrationHooks {

    public static final String MOD_ID = "advanced_solar_panels";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static AdvSolarHooks INSTANCE = new Noop();

    public abstract Optional<ItemStack> getItemAdvancedSolar();

    public abstract Optional<ItemStack> getItemHybridSolar();

    public abstract Optional<ItemStack> getItemUltimateSolar();

    public abstract Optional<ItemStack> getItemQuantumSolar();

    public static class Noop extends AdvSolarHooks {

        @Override
        public Optional<ItemStack> getItemAdvancedSolar() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemHybridSolar() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemUltimateSolar() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemQuantumSolar() {
            return Optional.empty();
        }

    }

}
