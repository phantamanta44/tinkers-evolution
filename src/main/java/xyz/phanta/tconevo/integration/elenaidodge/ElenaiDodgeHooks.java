package xyz.phanta.tconevo.integration.elenaidodge;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import javax.annotation.Nullable;
import java.util.Optional;

public abstract class ElenaiDodgeHooks {

    public static final String MOD_ID = "elenaidodge2";

    @IntegrationHooks.Inject(MOD_ID)
    public static final ElenaiDodgeHooks INSTANCE = new ElenaiDodgeHooks.Noop();

    Optional<ItemStack> getItemFeatheryIron();

    Optional<ItemStack> getItemFeatheryGold();

    @Nullable
    Enchantment getEnchLightweight();

    @Nullable
    Potion getPotionWeight();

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
