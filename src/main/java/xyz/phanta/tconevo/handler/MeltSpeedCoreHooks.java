package xyz.phanta.tconevo.handler;

import xyz.phanta.tconevo.TconEvoConfig;

public class MeltSpeedCoreHooks {

    public static int modifyMeltRate(int rate) {
        return (int)(rate * TconEvoConfig.tweaks.meltSpeedMultiplier);
    }

}
