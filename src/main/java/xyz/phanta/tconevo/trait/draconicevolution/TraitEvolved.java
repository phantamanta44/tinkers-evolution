package xyz.phanta.tconevo.trait.draconicevolution;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.jspecify.annotations.Nullable;
import slimeknights.tconstruct.library.events.ProjectileEvent;
import slimeknights.tconstruct.library.events.TinkerToolEvent;
import slimeknights.tconstruct.library.tinkering.Category;
import slimeknights.tconstruct.library.tools.ranged.ProjectileCore;
import slimeknights.tconstruct.library.utils.TagUtil;
import slimeknights.tconstruct.library.utils.Tags;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.tools.modifiers.ModReinforced;
import st.evening.mc.prelude.api.util.game.ItemHelperKt;
import xyz.phanta.tconevo.TconEvoConfig;
import xyz.phanta.tconevo.TconEvoMod;
import xyz.phanta.tconevo.capability.RatedEnergyStorage;
import xyz.phanta.tconevo.client.event.ItemStackBarEvent;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.integration.conarm.ConArmHooks;
import xyz.phanta.tconevo.trait.base.EnergeticModifier;
import xyz.phanta.tconevo.trait.base.StackableTrait;
import xyz.phanta.tconevo.util.ToolUtils;

public class TraitEvolved extends StackableTrait implements EnergeticModifier {

    public static final int COLOUR = 0xc89af4;

    public static final String TAG_EVOLVED_TIER = "EvolvedTier";

    public static int getEvolvedTier(ItemStack stack) {
        // backwards-compatibility
        NBTTagCompound tag = stack.getTagCompound();
        if (tag != null && tag.hasKey(TAG_EVOLVED_TIER, Constants.NBT.TAG_INT)) {
            return Math.max(tag.getInteger(TAG_EVOLVED_TIER), 1);
        }

        // not very nice to check this every time, but it makes the code slightly cleaner, i guess
        String traitId = ConArmHooks.INSTANCE.isTinkerArmour(stack)
                ? NameConst.ARMOUR_TRAIT_EVOLVED : NameConst.TRAIT_EVOLVED;
        return Math.max(ToolUtils.getTraitLevel(stack, traitId), 1);
    }

    public TraitEvolved(int level) {
        super(NameConst.TRAIT_EVOLVED, COLOUR, 3, level);
        if (level == 1) {
            TconEvoMod.PROXY.getToolCapHandler().addModifierCap(NameConst.TRAIT_EVOLVED, EvolvedCap::new);
            MinecraftForge.EVENT_BUS.register(this);
        }
    }

    @Override
    public void applyEffect(NBTTagCompound rootCompound, NBTTagCompound modifierTag) {
        if (modifierTag.getInteger("level") == 0) {
            super.applyEffect(rootCompound, modifierTag);
            rootCompound.setBoolean(ModReinforced.TAG_UNBREAKABLE, true);

            // add draconic modifiers
            for (ModifierDraconic mod : ModifierDraconic.allMods) {
                if (mod.isEligible(rootCompound) && !TinkerUtil.hasTrait(rootCompound, mod.identifier)) {
                    mod.apply(rootCompound);
                }
            }

            // since there are no hooks for ammo use, we set projectile-type things to broken
            if (TinkerUtil.hasCategory(rootCompound, Category.PROJECTILE) && rootCompound.getInteger(EvolvedCap.TAG_ENERGY) <= 0) {
                NBTTagCompound toolDataTag = TagUtil.getToolTag(rootCompound);
                toolDataTag.setBoolean(Tags.BROKEN, true);
                TagUtil.setToolTag(rootCompound, toolDataTag);
            }
        } else {
            super.applyEffect(rootCompound, modifierTag);
        }
    }

    @Override
    public int onToolDamage(ItemStack tool, int damage, int newDamage, EntityLivingBase entity) {
        if (!isCanonical(this, tool)) {
            return newDamage;
        }
        int energyCost = getOperationCost(tool);
        if (energyCost > 0) {
            final IEnergyStorage energy = tool.getCapability(CapabilityEnergy.ENERGY, null);
            if (energy != null) {
                energy.extractEnergy(energyCost, false);
            }
        }
        return 0; // no way in
    }

    @Override
    public int onToolHeal(ItemStack tool, int amount, int newAmount, EntityLivingBase entity) {
        if (!isCanonical(this, tool)) {
            return newAmount;
        }
        if (tool.getItem() instanceof ProjectileCore) {
            updateProjectileAmmo(tool);
        }
        return 0; // no way out
    }

    @Override
    public void miningSpeed(ItemStack tool, PlayerEvent.BreakSpeed event) {
        if (isCanonical(this, tool) && !canPerformOperation(tool)) {
            event.setNewSpeed(0.5F);
        }
    }

    @Override
    public float damage(ItemStack tool, EntityLivingBase player, EntityLivingBase target, float damage, float newDamage, boolean isCritical) {
        if (!isCanonical(this, tool)) {
            return newDamage;
        }
        return canPerformOperation(tool) ? newDamage : newDamage / 10F;
    }

    @SubscribeEvent
    public void onBreakExtraBlocks(TinkerToolEvent.ExtraBlockBreak event) {
        // doesn't account for additional energy cost of breaking many blocks, but whatever
        if (isToolWithStackableTrait(event.itemStack) && !canPerformOperation(event.itemStack)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onProjectileLaunch(ProjectileEvent.OnLaunch event) {
        if (!event.projectileEntity.world.isRemote) {
            // handle evolved projectile launcher
            ItemStack bowStack = event.launcher;
            if (bowStack != null && isToolWithStackableTrait(bowStack)) {
                if (event.projectile != null) {
                    if (!canPerformOperation(bowStack)) {
                        dampenVelocity(event.projectile);
                        event.projectile.tinkerProjectile.setPower(event.projectile.tinkerProjectile.getPower() / 10F);
                    }
                } else if (!canPerformOperation(bowStack)) {
                    dampenVelocity(event.projectileEntity);
                }
            }
            // handle evolved projectile
            if (event.projectile != null) {
                ItemStack ammoStack = event.projectile.tinkerProjectile.getItemStack();
                if (ammoStack.getItem() instanceof ProjectileCore && isToolWithStackableTrait(ammoStack)) {
                    event.projectile.pickupStatus = EntityArrow.PickupStatus.DISALLOWED;
                }
            }
        }
    }

    private static void dampenVelocity(Entity entity) {
        entity.motionX /= 10F;
        entity.motionY /= 10F;
        entity.motionZ /= 10F;
        entity.velocityChanged = true;
    }

    private boolean canPerformOperation(ItemStack tool) {
        int energyCost = getOperationCost(tool);
        if (energyCost <= 0) return true;
        final IEnergyStorage energy = tool.getCapability(CapabilityEnergy.ENERGY, null);
        return energy != null && energy.extractEnergy(energyCost, true) >= energyCost;
    }

    private static int getOperationCost(ItemStack stack) {
        return TconEvoConfig.moduleDraconicEvolution.getOperationEnergy(getEvolvedTier(stack));
    }

    @Override
    public int getPriority() {
        return 25; // mining speed and damage reductions should be applied after most "standard" modifiers
    }

    private void updateProjectileAmmo(ItemStack stack) {
        IEnergyStorage energy = stack.getCapability(CapabilityEnergy.ENERGY, null);
        if (energy instanceof EvolvedCap) {
            EvolvedCap cap = (EvolvedCap) energy;
            cap.updateProjectileAmmo(cap.getEnergyStored());
        }
    }

    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onItemStackBars(ItemStackBarEvent event) {
        if (isToolWithStackableTrait(event.stack)) {
            event.addForgeEnergyBar();
        }
    }

    public static class EvolvedCap implements RatedEnergyStorage, ICapabilityProvider {

        public static final String TAG_ENERGY = "EvolvedEnergy";

        protected final ItemStack stack;

        public EvolvedCap(ItemStack stack) {
            this.stack = stack;
        }

        @Override
        public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == CapabilityEnergy.ENERGY;
        }

        @Override
        public @Nullable <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
            return capability == CapabilityEnergy.ENERGY ? CapabilityEnergy.ENERGY.cast(this) : null;
        }

        @Override
        public int receiveEnergy(int maxReceive, boolean simulate, boolean ignoreTfrRate) {
            int tier = getEvolvedTier(stack);
            int stored = getEnergyStored(), capacity = getMaxEnergyStored(tier);
            int toTransfer = Math.min(maxReceive, capacity - stored);
            if (!ignoreTfrRate) {
                toTransfer = Math.min(toTransfer, TconEvoConfig.moduleDraconicEvolution.getRfTransfer(tier));
            }
            if (toTransfer > 0 && !simulate) {
                setEnergyStored(stored + toTransfer);
            }
            return toTransfer;
        }

        @Override
        public int extractEnergy(int maxExtract, boolean simulate, boolean ignoreTfrRate) {
            int stored = getEnergyStored();
            int toTransfer = Math.min(maxExtract, stored);
            if (toTransfer > 0 && !simulate) {
                setEnergyStored(stored - toTransfer);
            }
            return toTransfer;
        }

        public void setEnergyStored(int amount) {
            // we assume the amount is already bounds-checked
            ItemHelperKt.getOrCreateDataTag(stack).setInteger(TAG_ENERGY, amount);
            if (stack.getItem() instanceof ProjectileCore) {
                updateProjectileAmmo(amount);
            }
        }

        // update ammo based on energy for projectile-type things since there are no ammo use hooks
        // stored energy is passed in to potentially save a call to getEnergyStored
        private void updateProjectileAmmo(int amount) {
            ProjectileCore projItem = (ProjectileCore) stack.getItem();
            if (amount >= getOperationCost(stack)) {
                projItem.setAmmo(projItem.getMaxAmmo(stack), stack);
                NBTTagCompound toolDataTag = TagUtil.getToolTag(stack);
                toolDataTag.setBoolean(Tags.BROKEN, false);
                TagUtil.setToolTag(stack, toolDataTag);
            } else {
                projItem.setAmmo(0, stack);
            }
        }

        @Override
        public int getEnergyStored() {
            final NBTTagCompound tag = ItemHelperKt.getDataTagOrNull(stack);
            return tag != null ? tag.getInteger(TAG_ENERGY) : 0;
        }

        @Override
        public int getMaxEnergyStored() {
            return getMaxEnergyStored(getEvolvedTier(stack));
        }

        private int getMaxEnergyStored(int tier) {
            int capacity = TconEvoConfig.moduleDraconicEvolution.getBaseRfCapacity(tier);
            int energyTier = getEnergyTier();
            if (energyTier > 1) {
                capacity <<= energyTier - 1;
            }
            return capacity;
        }

        protected int getEnergyTier() {
            return ToolUtils.getTraitLevel(stack, NameConst.MOD_DRACONIC_ENERGY);
        }

        @Override
        public boolean canExtract() {
            return true;
        }

        @Override
        public boolean canReceive() {
            return true;
        }

    }

}
