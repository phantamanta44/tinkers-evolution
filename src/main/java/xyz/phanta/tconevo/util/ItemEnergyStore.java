package xyz.phanta.tconevo.util;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.energy.CapabilityEnergy;
import org.jspecify.annotations.Nullable;
import st.evening.mc.prelude.api.util.game.ItemHelperKt;
import xyz.phanta.tconevo.capability.RatedEnergyStorage;

public abstract class ItemEnergyStore implements RatedEnergyStorage, ICapabilityProvider {

    protected final ItemStack stack;

    public ItemEnergyStore(ItemStack stack) {
        this.stack = stack;
    }

    public abstract String getNbtKeyEnergy();

    public abstract double getEnergyTransferDivider();

    @Override
    public int receiveEnergy(int maxReceive, boolean simulate, boolean ignoreTfrRate) {
        int stored = getEnergyStored(), capacity = getMaxEnergyStored();
        int toTransfer = Math.min(maxReceive, capacity - stored);
        if (!ignoreTfrRate) {
            double rateLimit = getEnergyTransferDivider();
            if (rateLimit > 0D) {
                toTransfer = Math.min(toTransfer, (int) Math.ceil(capacity / rateLimit));
            }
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

    @Override
    public int getEnergyStored() {
        final NBTTagCompound tag = ItemHelperKt.getDataTagOrNull(stack);
        return tag != null ? tag.getInteger(getNbtKeyEnergy()) : 0;
    }

    public void setEnergyStored(int amount) {
        // we assume the amount is already bounds-checked
        ItemHelperKt.getOrCreateDataTag(stack).setInteger(getNbtKeyEnergy(), amount);
    }

    @Override
    public boolean canExtract() {
        return true;
    }

    @Override
    public boolean canReceive() {
        return true;
    }

    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityEnergy.ENERGY;
    }

    @Override
    public @Nullable <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityEnergy.ENERGY ? CapabilityEnergy.ENERGY.cast(this) : null;
    }

}
