package xyz.phanta.tconevo.client.handler;

import net.minecraft.item.ItemStack;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import slimeknights.tconstruct.library.client.CustomFontColor;
import slimeknights.tconstruct.library.tinkering.ITinkerable;
import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.library.utils.ToolHelper;
import st.evening.mc.prelude.api.util.text.NumberFormatHelperKt;
import xyz.phanta.tconevo.trait.base.EnergeticModifier;

import java.awt.Color;

public class EnergyTooltipHandler {

    // adapted from Tinkers' MEMES MemeEnergyTooltipHandler#onTooltip
    @SubscribeEvent
    public void onTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (!shouldDrawEnergyTooltip(stack)) return;
        final IEnergyStorage energy = stack.getCapability(CapabilityEnergy.ENERGY, null);
        if (energy == null) return;
        int stored = energy.getEnergyStored();
        int max = energy.getMaxEnergyStored();
        event.getToolTip().add(1, String.format("%s%s / %s",
                CustomFontColor.encodeColor(Color.HSBtoRGB(0.33F * stored / max, 1F, 0.67F)),
                NumberFormatHelperKt.toStringSI(stored, "RF"),
                NumberFormatHelperKt.toStringSI(max, "RF")));
    }

    private static boolean shouldDrawEnergyTooltip(ItemStack stack) {
        if (!(stack.getItem() instanceof ITinkerable)) {
            return false;
        }
        for (ITrait trait : ToolHelper.getTraits(stack)) {
            if (trait instanceof EnergeticModifier
                    && ((EnergeticModifier) trait).getEnergyType() == EnergeticModifier.EnergyType.FORGE_ENERGY) {
                return true;
            }
        }
        return false;
    }

}
