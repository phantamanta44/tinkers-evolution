package xyz.phanta.tconevo.mixin.core;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.NonNullList;
import net.minecraftforge.common.ISpecialArmor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.phanta.tconevo.handler.ArmourDamageCoreHooks;

@Mixin(value = ISpecialArmor.ArmorProperties.class, remap = false)
abstract class ISpecialArmorArmorPropertiesMixin {
    // delegates damaging of the armour stack to conarm if the armour damage fix is enabled
    @WrapOperation(
            method = "applyArmor(Lnet/minecraft/entity/EntityLivingBase;Lnet/minecraft/util/NonNullList;Lnet/minecraft/util/DamageSource;D)F",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/item/ItemStack;damageItem(ILnet/minecraft/entity/EntityLivingBase;)V"
            )
    )
    private static void applyArmor_damageItem(final ItemStack instance, final int amount,
                                              final EntityLivingBase entityIn, final Operation<Void> original,
                                              final EntityLivingBase entity, final NonNullList<ItemStack> inventory,
                                              final DamageSource source) {
        if (ArmourDamageCoreHooks.shouldDamageItem(instance, amount, entityIn, source)) {
            original.call(instance, amount, entityIn);
        }
    }
}
