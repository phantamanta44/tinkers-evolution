package xyz.phanta.tconevo.integration.baubles;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.IItemHandler;
import org.jspecify.annotations.Nullable;
import xyz.phanta.tconevo.integration.IntegrationHooks;

public abstract class BaublesHooks {

    public static final String MOD_ID = "baubles";

    @IntegrationHooks.Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static BaublesHooks INSTANCE = new Noop();

    @Nullable
    public abstract IItemHandler getBaublesInventory(EntityPlayer player);

    public static class Noop extends BaublesHooks {

        @Nullable
        @Override
        public IItemHandler getBaublesInventory(EntityPlayer player) {
            return null;
        }

    }

}
