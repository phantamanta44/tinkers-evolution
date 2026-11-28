package xyz.phanta.tconevo.integration.enderio;

import net.minecraft.item.ItemStack;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Collection;
import java.util.Collections;
import java.util.Optional;

public abstract class EnderIoHooks implements IntegrationHooks {

    public static final String MOD_ID = "enderio";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static EnderIoHooks INSTANCE = new Noop();

    public abstract Optional<ItemStack> getItemInvChargerSimple();

    public abstract Optional<ItemStack> getItemInvChargerBasic();

    public abstract Optional<ItemStack> getItemInvChargerNormal();

    public abstract Optional<ItemStack> getItemInvChargerVibrant();

    public abstract Collection<ItemStack> getSolarItems();

    public static class Noop extends EnderIoHooks {

        @Override
        public Optional<ItemStack> getItemInvChargerSimple() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemInvChargerBasic() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemInvChargerNormal() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemInvChargerVibrant() {
            return Optional.empty();
        }

        @Override
        public Collection<ItemStack> getSolarItems() {
            return Collections.emptyList();
        }

    }

}
