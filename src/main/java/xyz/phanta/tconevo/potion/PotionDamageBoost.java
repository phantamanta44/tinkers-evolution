package xyz.phanta.tconevo.potion;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.potion.Potion;
import net.minecraftforge.common.util.Constants;
import st.evening.mc.overture.attributes.OvertureAttributes;
import xyz.phanta.tconevo.TconEvoConfig;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.init.TconEvoPotions;

public class PotionDamageBoost extends Potion {

    public PotionDamageBoost() {
        super(false, 0xf81838);
        setBeneficial();
        setPotionName(TconEvoPotions.PREFIX + NameConst.POTION_DAMAGE_BOOST);
        if (TconEvoConfig.general.effectDamageBoostGeneric) {
            registerPotionAttributeModifier(
                    OvertureAttributes.INSTANCE.getDefns().getDamageDealt(), "04a1c278-b020-4218-8c76-658ac9697f34",
                    0D, Constants.AttributeModifierOperation.ADD_MULTIPLE);
        } else {
            registerPotionAttributeModifier(
                    SharedMonsterAttributes.ATTACK_DAMAGE, "a68351eb-5327-45da-a5c5-2af42f08300d",
                    0D, Constants.AttributeModifierOperation.ADD_MULTIPLE);
        }
    }

    public double getAttributeModifierAmount(int amplifier, AttributeModifier modifier) {
        return (amplifier + 1) * TconEvoConfig.general.effectDamageBoostBonusDamage;
    }

}
