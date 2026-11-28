package xyz.phanta.tconevo.integration.techreborn;

import io.github.phantamanta44.libnine.util.tuple.IPair;
import net.minecraft.item.ItemStack;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Collections;
import java.util.List;

public abstract class TechRebornHooks implements IntegrationHooks {

    public static final String MOD_ID = "techreborn";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static TechRebornHooks INSTANCE = new Noop();

    public abstract List<IPair<ItemStack, Integer>> getSolarPanels();

    public static class Noop extends TechRebornHooks {

        @Override
        public List<IPair<ItemStack, Integer>> getSolarPanels() {
            return Collections.emptyList();
        }

    }

}
