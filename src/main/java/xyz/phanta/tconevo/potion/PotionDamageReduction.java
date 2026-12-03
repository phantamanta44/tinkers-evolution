package xyz.phanta.tconevo.potion;

import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.potion.Potion;
import net.minecraftforge.common.util.Constants;
import st.evening.mc.overture.attributes.OvertureAttributes;
import xyz.phanta.tconevo.TconEvoConfig;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.init.TconEvoPotions;

public class PotionDamageReduction extends Potion {

    public PotionDamageReduction() {
        super(false, 0x5a059a);
        setBeneficial();
        setPotionName(TconEvoPotions.PREFIX + NameConst.POTION_DAMAGE_REDUCTION);
        registerPotionAttributeModifier(OvertureAttributes.INSTANCE.getDefns().getDamageTaken(), "44069cae-ab88-4f51-a373-005831e223f9",
                0D, Constants.AttributeModifierOperation.ADD_MULTIPLE);
    }

    public double getAttributeModifierAmount(int amplifier, AttributeModifier modifier) {
        return -(amplifier + 1) * TconEvoConfig.general.effectDamageReductionPercentage;
    }

}
