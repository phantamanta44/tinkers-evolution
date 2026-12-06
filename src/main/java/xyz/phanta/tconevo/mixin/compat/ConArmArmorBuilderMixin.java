package xyz.phanta.tconevo.mixin.compat;

import c4.conarm.lib.tinkering.ArmorBuilder;
import c4.conarm.lib.tinkering.TinkersArmor;
import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import slimeknights.mantle.util.RecipeMatch;
import slimeknights.tconstruct.library.modifiers.IModifier;
import xyz.phanta.tconevo.handler.ItemSensitiveModificationCoreHooks;

// unfortunately, this is a lot of copied code from TconToolBuilderMixin, but they must be separate mixins because this
// mixin is optional and the other one is not
@Mixin(value = ArmorBuilder.class, remap = false)
abstract class ConArmArmorBuilderMixin {
    // checks applicability for item-sensitive modifiers
    // the local variable capture can fail if some other mod injects a canApply call outside the expected scope...
    // but surely nobody will do that, right?
    @WrapOperation(
            method = "tryModifyArmor(Lnet/minecraft/util/NonNullList;Lnet/minecraft/item/ItemStack;Z)Lnet/minecraft/item/ItemStack;",
            at = @At(
                    value = "INVOKE",
                    target = "Lslimeknights/tconstruct/library/modifiers/IModifier;canApply(Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;)Z"
            )
    )
    private static boolean tryModifyTool_canApply(final IModifier instance, final ItemStack stack,
                                                  final ItemStack originalStack, final Operation<Boolean> original,
                                                  @Local(name = "match") final RecipeMatch.Match match) {
        return original.call(instance, stack, originalStack)
                && ItemSensitiveModificationCoreHooks.canApply(instance, stack, originalStack, match);
    }

    // applies item-sensitive modifiers
    @WrapOperation( // same note applies to the local here^
            method = "tryModifyArmor(Lnet/minecraft/util/NonNullList;Lnet/minecraft/item/ItemStack;Z)Lnet/minecraft/item/ItemStack;",
            at = @At(
                    value = "INVOKE",
                    target = "Lslimeknights/tconstruct/library/modifiers/IModifier;apply(Lnet/minecraft/item/ItemStack;)V"
            )
    )
    private static void tryModifyTool_apply(final IModifier instance, final ItemStack stack,
                                            final Operation<Void> original,
                                            @Local(name = "match") final RecipeMatch.Match match) {
        original.call(instance, stack);
        ItemSensitiveModificationCoreHooks.apply(instance, stack, match);
    }

    // removes the unbreakable tag from tool nbt so that replacing an evolved part doesn't leave the armour unbreakable
    // if the item is unbreakable because of modifiers, the tag will get reapplied by the rebuild
    @SuppressWarnings("DefaultAnnotationParam")
    @Inject(
            method = "rebuildArmor(Lnet/minecraft/nbt/NBTTagCompound;Lc4/conarm/lib/tinkering/TinkersArmor;)V",
            at = @At(value = "MIXINEXTRAS:EXPRESSION", shift = At.Shift.AFTER)
    )
    @Definition(id = "rootNBT", local = @Local(argsOnly = true, ordinal = 0, type = NBTTagCompound.class))
    @Definition(id = "removeTag", method = "Lnet/minecraft/nbt/NBTTagCompound;removeTag(Ljava/lang/String;)V", remap = true)
    @Expression("rootNBT.removeTag('EnchantEffect')")
    private static void rebuildArmor(final NBTTagCompound rootNBT, final TinkersArmor tinkersArmor,
                                     final CallbackInfo ci) {
        rootNBT.removeTag("Unbreakable");
    }
}
