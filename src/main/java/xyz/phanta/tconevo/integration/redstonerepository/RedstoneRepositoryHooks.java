package xyz.phanta.tconevo.integration.redstonerepository;

import net.minecraft.item.ItemStack;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Optional;

public abstract class RedstoneRepositoryHooks {

    public static final String MOD_ID = "redstonerepository";

    @IntegrationHooks.Inject(MOD_ID)
    public static RedstoneRepositoryHooks INSTANCE = new Noop();

    Optional<ItemStack> getItemGelidCapacitor();

    public static class Noop extends RedstoneRepositoryHooks {

        @Override
        public Optional<ItemStack> getItemGelidCapacitor() {
            return Optional.empty();
        }

    }

}
