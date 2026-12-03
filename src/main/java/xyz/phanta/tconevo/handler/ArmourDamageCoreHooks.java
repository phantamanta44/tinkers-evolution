package xyz.phanta.tconevo.handler;

import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import xyz.phanta.tconevo.TconEvoConfig;
import xyz.phanta.tconevo.integration.conarm.ConArmHooks;

public class ArmourDamageCoreHooks {

    public static boolean shouldDamageItem(ItemStack stack, int damage, EntityLivingBase owner, DamageSource source) {
        if (TconEvoConfig.moduleConstructsArmoury.fixConArmArmourDamage && ConArmHooks.INSTANCE.isTinkerArmour(stack)) {
            if (damage > 0 && owner instanceof EntityPlayer) {
                ArmorHelper.damageArmor(stack, source, damage, (EntityPlayer) owner);
            }
            return false;
        }
        return true;
    }

}
