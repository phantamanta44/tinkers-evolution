package xyz.phanta.tconevo.integration.advsolars;

import net.minecraft.item.ItemStack;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Optional;

public abstract class AdvSolarHooks implements IntegrationHooks {

    public static final String MOD_ID = "advanced_solar_panels";

    @Inject(MOD_ID)
    public static AdvSolarHooks INSTANCE = new Noop();

    Optional<ItemStack> getItemAdvancedSolar();

    Optional<ItemStack> getItemHybridSolar();

    Optional<ItemStack> getItemUltimateSolar();

    Optional<ItemStack> getItemQuantumSolar();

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
