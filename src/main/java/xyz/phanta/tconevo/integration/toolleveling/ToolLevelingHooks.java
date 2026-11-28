package xyz.phanta.tconevo.integration.toolleveling;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import xyz.phanta.tconevo.integration.IntegrationHooks;

public abstract class ToolLevelingHooks {

    public static final String MOD_ID = "tinkertoolleveling";

    @IntegrationHooks.Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static ToolLevelingHooks INSTANCE = new Noop();

    public abstract void addXp(ItemStack tool, int amount, EntityPlayer player);

    public static class Noop extends ToolLevelingHooks {

        @Override
        public void addXp(ItemStack tool, int amount, EntityPlayer player) {
            // NO-OP
        }

    }

}
