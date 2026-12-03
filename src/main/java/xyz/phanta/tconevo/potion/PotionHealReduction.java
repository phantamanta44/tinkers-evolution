package xyz.phanta.tconevo.potion;

import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.potion.Potion;
import net.minecraftforge.common.util.Constants;
import st.evening.mc.overture.attributes.OvertureAttributes;
import xyz.phanta.tconevo.TconEvoConfig;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.init.TconEvoPotions;

public class PotionHealReduction extends Potion {

    public PotionHealReduction() {
        super(true, 0x5f5d8e);
        setPotionName(TconEvoPotions.PREFIX + NameConst.POTION_MORTAL_WOUNDS);
        registerPotionAttributeModifier(
                OvertureAttributes.INSTANCE.getDefns().getHealingReceived(),
                "eb6100c6-1bd6-4a0f-be96-39b6bd1a91d1",
                0D, Constants.AttributeModifierOperation.ADD_MULTIPLE);
    }

    public double getAttributeModifierAmount(int amplifier, AttributeModifier modifier) {
        return Math.pow(1D - TconEvoConfig.general.effectMortalWoundsHealReduction, amplifier + 1) - 1D;
    }

}
