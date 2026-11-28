package xyz.phanta.tconevo.integration.actuallyadditions;

import net.minecraft.item.ItemStack;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Optional;

public abstract class ActuallyHooks implements IntegrationHooks {

    public static final String MOD_ID = "actuallyadditions";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static ActuallyHooks INSTANCE = new Noop();

    public abstract Optional<ItemStack> getItemBatterySingle();

    public abstract Optional<ItemStack> getItemBatteryDouble();

    public abstract Optional<ItemStack> getItemBatteryTriple();

    public abstract Optional<ItemStack> getItemBatteryQuadra();

    public abstract Optional<ItemStack> getItemBatteryPenta();

    public abstract Optional<ItemStack> getItemSolarPanel();

    public static class Noop extends ActuallyHooks {

        @Override
        public Optional<ItemStack> getItemBatterySingle() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemBatteryDouble() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemBatteryTriple() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemBatteryQuadra() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemBatteryPenta() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemSolarPanel() {
            return Optional.empty();
        }

    }

}
