package xyz.phanta.tconevo.integration.elenaidodge;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import org.jspecify.annotations.Nullable;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Optional;

public abstract class ElenaiDodgeHooks {

    public static final String MOD_ID = "elenaidodge2";

    @IntegrationHooks.Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static final ElenaiDodgeHooks INSTANCE = new ElenaiDodgeHooks.Noop();

    public abstract Optional<ItemStack> getItemFeatheryIron();

    public abstract Optional<ItemStack> getItemFeatheryGold();

    @Nullable
    public abstract Enchantment getEnchLightweight();

    @Nullable
    public abstract Potion getPotionWeight();

    public static class Noop extends ElenaiDodgeHooks {

        @Override
        public Optional<ItemStack> getItemFeatheryIron() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemFeatheryGold() {
            return Optional.empty();
        }

        @Nullable
        @Override
        public Enchantment getEnchLightweight() {
            return null;
        }

        @Nullable
        @Override
        public Potion getPotionWeight() {
            return null;
        }

    }

}
