package xyz.phanta.tconevo.integration.mekanism;

import net.minecraft.item.ItemStack;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Optional;

public abstract class MekanismHooks implements IntegrationHooks {

    public static final String MOD_ID = "mekanism";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static MekanismHooks INSTANCE = new Noop();

    public abstract Optional<ItemStack> getItemEnergyTablet();

    public static class Noop extends MekanismHooks {

        @Override
        public Optional<ItemStack> getItemEnergyTablet() {
            return Optional.empty();
        }

    }

}
