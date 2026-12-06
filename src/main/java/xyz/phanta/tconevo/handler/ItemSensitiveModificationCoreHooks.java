package xyz.phanta.tconevo.handler;

import net.minecraft.item.ItemStack;
import slimeknights.mantle.util.RecipeMatch;
import slimeknights.tconstruct.library.modifiers.IModifier;
import xyz.phanta.tconevo.trait.base.MatchSensitiveModifier;

public class ItemSensitiveModificationCoreHooks {

    // this behaves slightly differently from when it was a hook for the old coremod: instead of fully redirecting the
    // check to this, the new mixin just adds this as an additional clause, so we no longer call the original here
    public static boolean canApply(IModifier modifier, ItemStack stack, ItemStack original, RecipeMatch.Match match) {
        return !(modifier instanceof MatchSensitiveModifier
                && !((MatchSensitiveModifier) modifier).canApplyCustomWithMatch(stack, match));
    }

    // ditto^
    public static void apply(IModifier modifier, ItemStack stack, RecipeMatch.Match match) {
        if (modifier instanceof MatchSensitiveModifier) {
            ((MatchSensitiveModifier) modifier).applyEffectWithMatch(stack, match);
        }
    }

}
