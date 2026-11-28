package xyz.phanta.tconevo.integration.natura;

import xyz.phanta.tconevo.integration.IntegrationHooks;

public abstract class NaturaHooks implements IntegrationHooks {

    public static final String MOD_ID = "natura";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static NaturaHooks INSTANCE = new Noop();

    public static class Noop extends NaturaHooks {
        // NO-OP
    }

}
