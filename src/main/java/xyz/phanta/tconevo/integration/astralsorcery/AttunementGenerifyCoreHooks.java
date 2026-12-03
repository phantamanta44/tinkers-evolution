package xyz.phanta.tconevo.integration.astralsorcery;

import hellfirepvp.astralsorcery.common.constellation.IConstellation;
import net.minecraft.item.ItemStack;
import org.jspecify.annotations.Nullable;
import xyz.phanta.tconevo.init.TconEvoCaps;

import java.util.Objects;

public class AttunementGenerifyCoreHooks {

    @Nullable
    public static ItemStack tryAttuneItem(ItemStack stack, IConstellation constellation) {
        AstralConstellation constellationEnum = AstralHooks.INSTANCE.resolveConstellation(constellation);
        if (constellationEnum == null || !stack.hasCapability(TconEvoCaps.ASTRAL_ATTUNABLE, null)) {
            return null;
        }
        ItemStack result = stack.copy();
        Objects.requireNonNull(stack.getCapability(TconEvoCaps.ASTRAL_ATTUNABLE, null)).copyUnattunedProperties(result);
        Objects.requireNonNull(result.getCapability(TconEvoCaps.ASTRAL_ATTUNABLE, null)).attune(constellationEnum);
        return result;
    }

}
