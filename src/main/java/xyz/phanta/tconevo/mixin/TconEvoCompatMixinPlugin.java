package xyz.phanta.tconevo.mixin;

import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import zone.rong.mixinbooter.service.ModDiscoverer;

public class TconEvoCompatMixinPlugin implements IMixinConfigPlugin {
    private static final boolean deLoaded = ModDiscoverer.isModPresent("draconicevolution");

    @Override
    public boolean shouldApplyMixin(final String targetClassName, final String mixinClassName) {
        if (deLoaded) return true;
        switch (mixinClassName) {
            case "xyz.phanta.tconevo.mixin.compat.DETconToolCoreMixin":
            case "xyz.phanta.tconevo.mixin.compat.DEConArmArmorCoreMixin":
                return false;
            default:
                return true;
        }
    }
}
