package xyz.phanta.tconevo.integration.solarflux;

import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.stream.Stream;

public abstract class SolarFluxHooks implements IntegrationHooks {

    public static final String MOD_ID = "solarflux";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static SolarFluxHooks INSTANCE = new Noop();

    public abstract Stream<SolarCellData> getSolarTypes();

    public static class Noop extends SolarFluxHooks {

        @Override
        public Stream<SolarCellData> getSolarTypes() {
            return Stream.empty();
        }

    }

}
