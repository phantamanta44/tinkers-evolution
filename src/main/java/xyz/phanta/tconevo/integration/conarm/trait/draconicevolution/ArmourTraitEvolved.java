package xyz.phanta.tconevo.integration.conarm.trait.draconicevolution;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.jspecify.annotations.Nullable;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.tools.modifiers.ModReinforced;
import st.evening.mc.prelude.api.util.game.ItemHelperKt;
import xyz.phanta.tconevo.TconEvoConfig;
import xyz.phanta.tconevo.TconEvoMod;
import xyz.phanta.tconevo.capability.EnergyShield;
import xyz.phanta.tconevo.client.event.ItemStackBarEvent;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.init.TconEvoCaps;
import xyz.phanta.tconevo.integration.conarm.ConArmHooks;
import xyz.phanta.tconevo.integration.conarm.trait.base.StackableArmourTrait;
import xyz.phanta.tconevo.trait.base.EnergeticModifier;
import xyz.phanta.tconevo.trait.draconicevolution.TraitEvolved;
import xyz.phanta.tconevo.util.ToolUtils;

public class ArmourTraitEvolved extends StackableArmourTrait implements EnergeticModifier {

    private static final String TAG_EVOLVED_INIT = "ConArmEvolvedInit";

    public ArmourTraitEvolved(int level) {
        super(NameConst.TRAIT_EVOLVED, TraitEvolved.COLOUR, 3, level);
        if (level == 1) {
            TconEvoMod.PROXY.getToolCapHandler().addModifierCap(NameConst.ARMOUR_TRAIT_EVOLVED, EvolvedArmourCap::new);
            MinecraftForge.EVENT_BUS.register(this);
        }
    }

    @Override
    public void applyEffect(NBTTagCompound rootCompound, NBTTagCompound modifierTag) {
        if (modifierTag.getInteger("level") == 0) {
            super.applyEffect(rootCompound, modifierTag);
            rootCompound.setBoolean(ModReinforced.TAG_UNBREAKABLE, true);
            // at tool building time, there's no possible way to know what armour type the item is, so we defer in that case
            EntityEquipmentSlot slot = ConArmHooks.INSTANCE.getArmourType(rootCompound);
            if (slot != null) {
                initDraconicModifiers(rootCompound, slot);
            }
        } else {
            super.applyEffect(rootCompound, modifierTag);
        }
    }

    public void initDraconicModifiers(NBTTagCompound rootTag, EntityEquipmentSlot slot) {
        if (rootTag.hasKey(TAG_EVOLVED_INIT)) {
            return;
        }
        for (ArmourModDraconic mod : ArmourModDraconic.allMods) {
            if (mod.isEligible(rootTag, slot) && !TinkerUtil.hasTrait(rootTag, mod.identifier)) {
                mod.apply(rootTag);
            }
        }
        rootTag.setBoolean(TAG_EVOLVED_INIT, true);
    }

    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onItemStackBars(ItemStackBarEvent event) {
        if (isToolWithStackableTrait(event.stack)) {
            event.addForgeEnergyBar();
        }
    }

    private static class EvolvedArmourCap extends TraitEvolved.EvolvedCap implements EnergyShield {

        private static final String TAG_SHIELD = "EvolvedShieldPoints", TAG_ENTROPY = "EvolvedShieldEntropy";

        EvolvedArmourCap(ItemStack stack) {
            super(stack);
        }

        @Override
        public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == TconEvoCaps.ENERGY_SHIELD || super.hasCapability(capability, facing);
        }

        @Override
        public @Nullable <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
            return capability == TconEvoCaps.ENERGY_SHIELD
                    ? TconEvoCaps.ENERGY_SHIELD.cast(this) : super.getCapability(capability, facing);
        }

        // override to remove the projectile-handling code
        @Override
        public void setEnergyStored(int amount) {
            // we assume the amount is already bounds-checked
            ItemHelperKt.getOrCreateDataTag(stack).setInteger(TAG_ENERGY, amount);
        }

        @Override
        protected int getEnergyTier() {
            return ToolUtils.getTraitLevel(stack, NameConst.ARMOUR_MOD_DRACONIC_ENERGY);
        }

        @Override
        public float getShieldPoints() {
            final NBTTagCompound tag = ItemHelperKt.getDataTagOrNull(stack);
            return tag != null ? tag.getFloat(TAG_SHIELD) : 0F;
        }

        @Override
        public float getShieldCapacity() {
            return TconEvoConfig.moduleDraconicEvolution.getBaseShieldCapacity(TraitEvolved.getEvolvedTier(stack))
                    * ToolUtils.getTraitLevel(stack, NameConst.ARMOUR_MOD_DRACONIC_SHIELD_CAPACITY)
                    * getShieldPartition(EntityLiving.getSlotForItemStack(stack));
        }

        @Override
        public int getShieldCost() {
            return TconEvoConfig.moduleDraconicEvolution.getShieldRecoveryEnergy(TraitEvolved.getEvolvedTier(stack));
        }

        @Override
        public void setShield(float amount) {
            ItemHelperKt.getOrCreateDataTag(stack).setFloat(TAG_SHIELD, MathHelper.clamp(amount, 0F, getShieldCapacity()));
        }

        @Override
        public float getEntropy() {
            final NBTTagCompound tag = ItemHelperKt.getDataTagOrNull(stack);
            return tag != null ? tag.getFloat(TAG_ENTROPY) : 0F;
        }

        @Override
        public float getShieldRecovery() {
            return (float) TconEvoConfig.moduleDraconicEvolution.getBaseShieldRecovery(TraitEvolved.getEvolvedTier(stack))
                    * ToolUtils.getTraitLevel(stack, NameConst.ARMOUR_MOD_DRACONIC_SHIELD_RECOVERY);
        }

        @Override
        public void setEntropy(float amount) {
            ItemHelperKt.getOrCreateDataTag(stack).setFloat(TAG_ENTROPY, MathHelper.clamp(amount, 0F, 100F));
        }

        @Override
        public void onDamageAbsorbed(float damage, EntityPlayer player) {
            if (TconEvoConfig.moduleDraconicEvolution.shieldedDamageGrantsToolXp) {
                ConArmHooks.INSTANCE.addArmourXpFromDamage(stack, damage, player);
            }
        }

        private static float getShieldPartition(EntityEquipmentSlot slot) {
            switch (slot) {
                case HEAD:
                case FEET:
                    return 0.15F;
                case CHEST:
                    return 0.4F;
                case LEGS:
                    return 0.3F;
                default:
                    return 1F;
            }
        }

    }

}
