package xyz.phanta.tconevo.integration.naturalabsorption;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import org.jspecify.annotations.Nullable;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Optional;

public abstract class NaturalAbsorptionHooks {

    public static final String MOD_ID = "naturalabsorption";

    @IntegrationHooks.Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static NaturalAbsorptionHooks INSTANCE = new Noop();

    public abstract Optional<ItemStack> getItemAbsorptionBook();

    @Nullable
    public abstract Enchantment getEnchAbsorption();

    public static class Noop extends NaturalAbsorptionHooks {

        @Override
        public Optional<ItemStack> getItemAbsorptionBook() {
            return Optional.empty();
        }

        @Nullable
        @Override
        public Enchantment getEnchAbsorption() {
            return null;
        }

    }

}
