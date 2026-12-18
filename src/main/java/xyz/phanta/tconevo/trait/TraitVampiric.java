package xyz.phanta.tconevo.trait;

import com.google.common.collect.Multimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.Constants;
import slimeknights.tconstruct.library.traits.AbstractTrait;
import st.evening.mc.overture.attributes.OvertureAttributes;
import xyz.phanta.tconevo.TconEvoConfig;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.util.ToolUtils;

import java.util.List;
import java.util.UUID;

public class TraitVampiric extends AbstractTrait {

    private static final UUID ATTR_LIFE_STEAL = UUID.fromString("58c10879-28f3-49a0-9bf5-e9db6c6a3f68");

    public TraitVampiric() {
        super(NameConst.TRAIT_VAMPIRIC, 0x730100);
    }

    @Override
    public void getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack,
                                      final Multimap<String, AttributeModifier> attributeMap) {
        if (slot != EntityEquipmentSlot.MAINHAND) return;
        attributeMap.put(OvertureAttributes.INSTANCE.getDefns().getLifeSteal().getName(), new AttributeModifier(
                ATTR_LIFE_STEAL, "Vampiric Life Steal",
                TconEvoConfig.general.traitVampiricConversionRatio,
                Constants.AttributeModifierOperation.ADD_MULTIPLE));
    }

    @Override
    public List<String> getExtraInfo(ItemStack tool, NBTTagCompound modifierTag) {
        return ToolUtils.formatExtraInfoPercent(identifier, (float) TconEvoConfig.general.traitVampiricConversionRatio);
    }

}
