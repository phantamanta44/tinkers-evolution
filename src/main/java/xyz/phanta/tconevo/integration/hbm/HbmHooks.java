package xyz.phanta.tconevo.integration.hbm;

import xyz.phanta.tconevo.integration.IntegrationHooks;

public abstract class HbmHooks implements IntegrationHooks {

    public static final String MOD_ID = "hbm";

    @Inject(value = MOD_ID, sided = true, customCheck = true)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static HbmHooks INSTANCE = new Noop();

    static boolean shouldLoadIntegration() {
        try {
            // disable integration for HBM-CE, which is more or less an entirely different mod from HBM-Extended
            Class.forName("com.hbm.inventory.ChemplantRecipes");
        } catch (ClassNotFoundException e) {
            return false;
        }
        return true;
    }

    public static class Noop extends HbmHooks {
        // NO-OP
    }

}
