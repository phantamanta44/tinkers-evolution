package xyz.phanta.tconevo.integration.forestry;

import net.minecraft.item.ItemStack;
import xyz.phanta.tconevo.integration.IntegrationHooks;
import xyz.phanta.tconevo.integration.draconicevolution.DraconicHooks;
import xyz.phanta.tconevo.util.CapInstanceConsumer;

import java.util.Optional;

public abstract class ForestryHooks implements IntegrationHooks {

    public static final String MOD_ID = "forestry";

    @Inject(MOD_ID)
    public static ForestryHooks INSTANCE = new Noop();

    static boolean isLoaded() {
        return !(INSTANCE instanceof DraconicHooks.Noop);
    }

    Optional<ItemStack> getItemWovenSilk();

    void registerApiaristArmourCap(CapInstanceConsumer register);

    public static class Noop extends ForestryHooks {

        @Override
        public Optional<ItemStack> getItemWovenSilk() {
            return Optional.empty();
        }

        @Override
        public void registerApiaristArmourCap(CapInstanceConsumer register) {
            // NO-OP
        }

    }

}
