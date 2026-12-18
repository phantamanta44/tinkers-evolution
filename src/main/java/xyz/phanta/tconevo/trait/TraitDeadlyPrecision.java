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

public class TraitDeadlyPrecision extends AbstractTrait {

    private static final UUID ATTR_CRIT_DAMAGE = UUID.fromString("ff201568-0fb2-4af4-af91-f5532d292379");

    public TraitDeadlyPrecision() {
        super(NameConst.TRAIT_DEADLY_PRECISION, 0x15fe90);
    }

    @Override
    public void getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack,
                                      final Multimap<String, AttributeModifier> attributeMap) {
        if (slot != EntityEquipmentSlot.MAINHAND) return;
        attributeMap.put(OvertureAttributes.INSTANCE.getDefns().getCritDamage().getName(), new AttributeModifier(
                ATTR_CRIT_DAMAGE, "Deadly Precision Crit Damage",
                TconEvoConfig.general.traitDeadlyPrecisionBonusDamage,
                Constants.AttributeModifierOperation.ADD_MULTIPLE));
    }

    @Override
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        return ToolUtils.formatExtraInfoPercent(
                identifier, (float) TconEvoConfig.general.traitDeadlyPrecisionBonusDamage);
    }

}
