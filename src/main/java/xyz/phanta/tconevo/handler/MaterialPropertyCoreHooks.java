package xyz.phanta.tconevo.handler;

import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import org.jspecify.annotations.Nullable;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.traits.ITrait;
import xyz.phanta.tconevo.TconEvoConfig;
import xyz.phanta.tconevo.TconEvoMod;

public class MaterialPropertyCoreHooks {

    public static void addTrait(Material material, ITrait trait, @Nullable String partType) {
        MaterialOverrideHandler.putOverriddenTrait(material, partType, trait);
    }

    public static boolean handleDuplicateMaterial(Material material) { // not binary-compatible with the old coremod!
        if (TconEvoConfig.overrideMaterials) {
            Material overridingMaterial = TinkerRegistry.getMaterial(material.identifier);
            if (TinkerRegistry.getTrace(overridingMaterial).matches(TconEvoMod.INSTANCE)) {
                ModContainer owningMod = Loader.instance().activeModContainer();
                TconEvoMod.LOGGER.info("Overriding duplicate material {} registered by {}",
                        material.identifier, owningMod != null ? owningMod.getModId() : "unknown");
                MaterialOverrideHandler.override(overridingMaterial.identifier, material);
                return true;
            }
        }
        return false;
    }

}
