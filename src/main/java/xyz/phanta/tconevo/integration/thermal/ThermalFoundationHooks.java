package xyz.phanta.tconevo.integration.thermal;

import xyz.phanta.tconevo.integration.IntegrationHooks;

public abstract class ThermalFoundationHooks implements IntegrationHooks {

    public static final String MOD_ID = "thermalfoundation";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static ThermalFoundationHooks INSTANCE = new Noop();

    public static class Noop extends ThermalFoundationHooks {
        // NO-OP
    }

}
