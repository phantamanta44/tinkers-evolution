package xyz.phanta.tconevo.trait;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.mantle.util.RecipeMatch;
import slimeknights.tconstruct.library.modifiers.IToolMod;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;
import slimeknights.tconstruct.library.modifiers.ModifierTrait;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.ToolHelper;
import slimeknights.tconstruct.tools.modifiers.ModMendingMoss;
import st.evening.mc.prelude.api.util.data.NbtHelperKt;
import st.evening.mc.prelude.api.util.game.ItemHelperKt;
import xyz.phanta.tconevo.TconEvoConfig;
import xyz.phanta.tconevo.TconEvoMod;
import xyz.phanta.tconevo.capability.PowerWrapper;
import xyz.phanta.tconevo.client.event.ItemStackBarEvent;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.trait.base.EnergeticModifier;
import xyz.phanta.tconevo.trait.base.MatchSensitiveModifier;
import xyz.phanta.tconevo.util.ItemEnergyStore;

import java.util.Objects;

public class ModifierFluxed extends ModifierTrait implements MatchSensitiveModifier, EnergeticModifier {

    public static final int COLOUR = 0xa93f3b;

    private static final int DEFAULT_ENERGY_MAX = 20000; // energy cell capacity if an item match fails for some reason
    private static final String TAG_ENERGY_MAX = "FluxedEnergyMax", TAG_ENERGY = "FluxedEnergy";

    public ModifierFluxed() {
        super(NameConst.MOD_FLUXED, COLOUR);
        aspects.remove(aspects.lastIndexOf(ModifierAspect.freeModifier));
        addAspects(new ModifierAspect.FreeFirstModifierAspect(this, 1));

        TconEvoMod.PROXY.getToolCapHandler().addModifierCap(this, FluxedEnergyStore::new);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @Override
    public boolean canApplyCustom(ItemStack stack) {
        return !PowerWrapper.isPowered(stack) || (TconEvoConfig.general.modFluxedReplaceable && isToolWithTrait(stack));
    }

    @Override
    public boolean canApplyTogether(IToolMod otherModifier) {
        return !(otherModifier instanceof ModMendingMoss);
    }

    @Override
    public boolean canApplyCustomWithMatch(ItemStack tool, RecipeMatch.Match match) {
        double divider = TconEvoConfig.general.modFluxedDurabilityThresholdDivider;
        if (divider == 0D) return true;
        if (match.stacks.isEmpty()) return false;
        final IEnergyStorage energy = match.stacks.get(0).getCapability(CapabilityEnergy.ENERGY, null);
        return energy != null && ToolHelper.getMaxDurability(tool) >= (int) Math.ceil(energy.getMaxEnergyStored() / divider);
    }

    @Override
    public void applyEffectWithMatch(ItemStack tool, RecipeMatch.Match match) {
        NBTTagCompound tag = TagUtil.getTagSafe(tool);
        write_energy_data:
        {
            if (!match.stacks.isEmpty()) {
                ItemStack energyCell = match.stacks.get(0);
                if (energyCell.hasCapability(CapabilityEnergy.ENERGY, null)) {
                    IEnergyStorage energy = Objects.requireNonNull(energyCell.getCapability(CapabilityEnergy.ENERGY, null));
                    int energyMax = Math.max(energy.getMaxEnergyStored(), 1);
                    tag.setInteger(TAG_ENERGY_MAX, energyMax);
                    tag.setInteger(TAG_ENERGY, MathHelper.clamp(energy.getEnergyStored(), 0, energyMax));
                    break write_energy_data;
                }
            }
            tag.setInteger(TAG_ENERGY_MAX, DEFAULT_ENERGY_MAX);
            tag.setInteger(TAG_ENERGY, 0);
        }
        tool.setTagCompound(tag);
    }

    @Override
    public int onToolDamage(ItemStack tool, int damage, int newDamage, EntityLivingBase entity) {
        return doDamageReduction(tool, newDamage, TconEvoConfig.general.modFluxedEnergyCostTools);
    }

    public static int doDamageReduction(ItemStack tool, int damage, int unitCost) {
        if (damage > 0 && tool.hasCapability(CapabilityEnergy.ENERGY, null)) {
            int cost = damage * unitCost;
            int spent = Objects.requireNonNull(tool.getCapability(CapabilityEnergy.ENERGY, null)).extractEnergy(cost, false);
            if (spent >= cost) {
                return 0;
            } else if (spent > 0) {
                return Math.max(damage - (int) Math.ceil(damage * (spent / (float) cost)), 0);
            }
        }
        return damage;
    }

    @Override
    public int getPriority() {
        return 25;
    }

    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onItemStackBars(ItemStackBarEvent event) {
        if (isToolWithTrait(event.stack)) {
            event.addForgeEnergyBar();
        }
    }

    public static class FluxedEnergyStore extends ItemEnergyStore {

        public FluxedEnergyStore(ItemStack stack) {
            super(stack);
        }

        @Override
        public String getNbtKeyEnergy() {
            return TAG_ENERGY;
        }

        @Override
        public double getEnergyTransferDivider() {
            return TconEvoConfig.general.modFluxedEnergyTransferDivider;
        }

        @Override
        public int getMaxEnergyStored() {
            final NBTTagCompound tag = ItemHelperKt.getDataTagOrNull(stack);
            if (tag == null) return DEFAULT_ENERGY_MAX;
            final Integer energyMax = NbtHelperKt.getIntOrNull(tag, TAG_ENERGY_MAX);
            return energyMax != null ? energyMax : DEFAULT_ENERGY_MAX;
        }

    }

}
