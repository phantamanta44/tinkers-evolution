package xyz.phanta.tconevo.init;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.CapabilityManager;
import st.evening.mc.prelude.api.capability.TrivialCapabilityStorage;
import xyz.phanta.tconevo.capability.AstralAttunable;
import xyz.phanta.tconevo.capability.EnergyShield;
import xyz.phanta.tconevo.capability.EuStore;

@SuppressWarnings("NotNullFieldNotInitialized")
public class TconEvoCaps {

    @CapabilityInject(EnergyShield.class)
    public static Capability<EnergyShield> ENERGY_SHIELD;
    @CapabilityInject(AstralAttunable.class)
    public static Capability<AstralAttunable> ASTRAL_ATTUNABLE;
    @CapabilityInject(EuStore.class)
    public static Capability<EuStore> EU_STORE;

    public static void init() {
        CapabilityManager.INSTANCE.register(EnergyShield.class, TrivialCapabilityStorage.INSTANCE.invoke(), EnergyShield.Noop::new);
        CapabilityManager.INSTANCE.register(AstralAttunable.class, TrivialCapabilityStorage.INSTANCE.invoke(), AstralAttunable.Noop::new);
        CapabilityManager.INSTANCE.register(EuStore.class, TrivialCapabilityStorage.INSTANCE.invoke(), EuStore.Noop::new);
    }

}
