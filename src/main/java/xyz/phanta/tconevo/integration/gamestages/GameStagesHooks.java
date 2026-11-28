package xyz.phanta.tconevo.integration.gamestages;

import xyz.phanta.tconevo.integration.IntegrationHooks;

public abstract class GameStagesHooks implements IntegrationHooks {

    public static final String MOD_ID = "gamestages";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static GameStagesHooks INSTANCE = new Noop();

    public abstract void startBypass();

    public abstract void endBypass();

    public static class Noop extends GameStagesHooks {

        @Override
        public void startBypass() {
            // NO-OP
        }

        @Override
        public void endBypass() {
            // NO-OP
        }

    }

}
