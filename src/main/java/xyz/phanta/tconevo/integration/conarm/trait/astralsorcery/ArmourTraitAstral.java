package xyz.phanta.tconevo.integration.conarm.trait.astralsorcery;

import c4.conarm.lib.traits.AbstractArmorTrait;
import net.minecraft.item.ItemStack;
import org.jspecify.annotations.Nullable;
import slimeknights.tconstruct.library.modifiers.IModifier;
import xyz.phanta.tconevo.TconEvoMod;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.integration.astralsorcery.AstralConstellation;
import xyz.phanta.tconevo.integration.conarm.TconEvoArmourTraits;
import xyz.phanta.tconevo.trait.astralsorcery.TraitAstral;

public class ArmourTraitAstral extends AbstractArmorTrait {

    public ArmourTraitAstral() {
        super(NameConst.TRAIT_ASTRAL, TraitAstral.COLOUR);
        TconEvoMod.PROXY.getToolCapHandler().addModifierCap(this, AttunableArmourHandler::new);
    }

    private static class AttunableArmourHandler extends TraitAstral.AttunableToolHandler {

        public AttunableArmourHandler(ItemStack stack) {
            super(stack);
        }

        @Nullable
        @Override
        protected IModifier getModifier(AstralConstellation constellation) {
            return TconEvoArmourTraits.MOD_ATTUNED.get(constellation);
        }

    }

}
