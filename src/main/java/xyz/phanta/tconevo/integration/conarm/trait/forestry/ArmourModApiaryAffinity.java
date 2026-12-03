package xyz.phanta.tconevo.integration.conarm.trait.forestry;

import c4.conarm.lib.modifiers.ArmorModifierTrait;
import st.evening.mc.prelude.api.util.collection.CapabilityMap;
import xyz.phanta.tconevo.TconEvoMod;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.integration.forestry.ForestryHooks;

public class ArmourModApiaryAffinity extends ArmorModifierTrait {

    public ArmourModApiaryAffinity() {
        super(NameConst.MOD_APIARY_AFFINITY, 0xf4e8a6);
        if (ForestryHooks.INSTANCE.isLoaded()) {
            TconEvoMod.PROXY.getToolCapHandler().addModifierCap(this, s -> {
                final CapabilityMap caps = new CapabilityMap();
                ForestryHooks.INSTANCE.registerApiaristArmourCap(caps::set);
                return caps;
            });
        }
    }

}
