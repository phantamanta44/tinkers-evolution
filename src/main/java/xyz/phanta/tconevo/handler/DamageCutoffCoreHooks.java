package xyz.phanta.tconevo.handler;

import xyz.phanta.tconevo.TconEvoConfig;

public class DamageCutoffCoreHooks {

    public static boolean shouldIgnoreCutoff() {
        return TconEvoConfig.tweaks.disableDamageCutoff;
    }

}
