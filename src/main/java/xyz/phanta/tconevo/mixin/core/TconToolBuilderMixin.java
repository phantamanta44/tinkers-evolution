package xyz.phanta.tconevo.mixin.core;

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
import slimeknights.tconstruct.library.tinkering.TinkersItem;
import slimeknights.tconstruct.library.utils.ToolBuilder;
import xyz.phanta.tconevo.handler.ItemSensitiveModificationCoreHooks;

// see also: ConArmArmorBuilderMixin
@Mixin(value = ToolBuilder.class, remap = false)
abstract class TconToolBuilderMixin {
    // checks applicability for item-sensitive modifiers
    // the local variable capture can fail if some other mod injects a canApply call outside the expected scope...
    // but surely nobody will do that, right?
    @WrapOperation(
            method = "tryModifyTool(Lnet/minecraft/util/NonNullList;Lnet/minecraft/item/ItemStack;Z)Lnet/minecraft/item/ItemStack;",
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
            method = "tryModifyTool(Lnet/minecraft/util/NonNullList;Lnet/minecraft/item/ItemStack;Z)Lnet/minecraft/item/ItemStack;",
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

    // removes the unbreakable tag from tool nbt so that replacing an evolved part doesn't leave the tool unbreakable
    // if the item is unbreakable because of modifiers, the tag will get reapplied by the rebuild
    @Inject(
            method = "rebuildTool(Lnet/minecraft/nbt/NBTTagCompound;Lslimeknights/tconstruct/library/tinkering/TinkersItem;)V",
            at = @At(value = "MIXINEXTRAS:EXPRESSION", shift = At.Shift.AFTER)
    )
    @Definition(id = "rootNBT", local = @Local(argsOnly = true, ordinal = 0, type = NBTTagCompound.class))
    @Definition(id = "removeTag", method = "Lnet/minecraft/nbt/NBTTagCompound;removeTag(Ljava/lang/String;)V")
    @Expression("rootNBT.removeTag('EnchantEffect')")
    private static void rebuildTool(final NBTTagCompound rootNBT, final TinkersItem tinkersItem,
                                    final CallbackInfo ci) {
        rootNBT.removeTag("Unbreakable");
    }
}
