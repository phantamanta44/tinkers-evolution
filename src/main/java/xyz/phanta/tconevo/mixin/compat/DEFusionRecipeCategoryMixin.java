package xyz.phanta.tconevo.mixin.compat;

import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionRecipe;
import com.brandon3055.draconicevolution.integration.jei.FusionRecipeCategory;
import com.llamalad7.mixinextras.sugar.Local;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IRecipeWrapper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.phanta.tconevo.integration.draconicevolution.client.DraconicJeiCoreHooks;

@Mixin(value = FusionRecipeCategory.class, remap = false)
abstract class DEFusionRecipeCategoryMixin {
    // properly applies modifiers to the input/output stacks in our custom fusion upgrade recipes
    @Inject(
            method = "setRecipe(Lmezz/jei/api/gui/IRecipeLayout;Lmezz/jei/api/recipe/IRecipeWrapper;Lmezz/jei/api/ingredients/IIngredients;)V",
            at = @At( // subtly different from the old coremod's injection point, but not in a way that matters
                    value = "INVOKE",
                    target = "Lmezz/jei/api/gui/IGuiItemStackGroup;set(Lmezz/jei/api/ingredients/IIngredients;)V",
                    shift = At.Shift.AFTER
            )
    )
    public void setRecipe(final IRecipeLayout recipeLayout, final IRecipeWrapper recipeWrapper,
                          final IIngredients ingredients, final CallbackInfo ci,
                          @Local(name = "recipe") final IFusionRecipe recipe) {
        DraconicJeiCoreHooks.fixFusionRecipe(recipeLayout, recipe);
    }
}
