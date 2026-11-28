package xyz.phanta.tconevo.integration.thaumcraft;

import net.minecraft.entity.player.EntityPlayer;
import xyz.phanta.tconevo.integration.IntegrationHooks;

public abstract class ThaumHooks implements IntegrationHooks {

    public static final String MOD_ID = "thaumcraft";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static ThaumHooks INSTANCE = new Noop();

    public abstract void applyWarp(EntityPlayer player, int amount);

    public static class Noop extends ThaumHooks {

        @Override
        public void applyWarp(EntityPlayer player, int amount) {
            // NO-OP
        }

    }

}
