package xyz.phanta.tconevo.mixin.compat;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import slimeknights.tconstruct.library.tinkering.TinkersItem;
import thaumcraft.common.lib.crafting.InfusionEnchantmentRecipe;
import thaumcraft.common.lib.enchantment.EnumInfusionEnchantment;

import java.util.List;

@Mixin(value = InfusionEnchantmentRecipe.class, remap = false)
abstract class TCInfusionEnchantmentRecipeMixin {
    @Shadow
    EnumInfusionEnchantment enchantment;

    // adds a check for tinkers' item tool classes to the infusion enchantment matcher
    @Inject(
            method = "matches(Ljava/util/List;Lnet/minecraft/item/ItemStack;Lnet/minecraft/world/World;Lnet/minecraft/entity/player/EntityPlayer;)Z",
            at = @At(value = "MIXINEXTRAS:EXPRESSION", shift = At.Shift.AFTER)
    )
    @Definition(id = "cool", local = @Local(name = "cool", type = boolean.class))
    @Expression("cool = false")
    private void matches(final List<ItemStack> input, final ItemStack central, final World world,
                         final EntityPlayer player, final CallbackInfoReturnable<Boolean> cir,
                         @Local(name = "cool") final LocalBooleanRef cool) {
        if (!cool.get() /* in case another mod adds a check */ && central.getItem() instanceof TinkersItem) {
            for (final String toolClass : central.getItem().getToolClasses(central)) {
                if (enchantment.toolClasses.contains(toolClass)) {
                    cool.set(true);
                    break;
                }
            }
        }
    }
}
