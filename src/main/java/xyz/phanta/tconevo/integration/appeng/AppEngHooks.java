package xyz.phanta.tconevo.integration.appeng;

import xyz.phanta.tconevo.integration.IntegrationHooks;

public abstract class AppEngHooks implements IntegrationHooks {

    public static final String MOD_ID = "appliedenergistics2";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static AppEngHooks INSTANCE = new Noop();

    public static class Noop extends AppEngHooks {
        // NO-OP
    }

}
