package xyz.phanta.tconevo.integration.ic2;

import ic2.api.item.ElectricItem;
import ic2.api.item.IBackupElectricItemManager;
import ic2.api.item.IElectricItem;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import org.jspecify.annotations.Nullable;
import slimeknights.tconstruct.library.client.CustomFontColor;
import st.evening.mc.prelude.api.util.text.NumberFormatHelperKt;
import xyz.phanta.tconevo.capability.EuStore;
import xyz.phanta.tconevo.init.TconEvoCaps;

import java.awt.Color;

public class EuStoreItemHandler implements IBackupElectricItemManager {

    public static final EuStoreItemHandler INSTANCE = new EuStoreItemHandler();

    private static final EntityEquipmentSlot[] ARMOUR_SLOTS = {
            EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET
    };

    private EuStoreItemHandler() {
        // NO-OP
    }

    @Override
    public boolean handles(ItemStack stack) {
        return stack.hasCapability(TconEvoCaps.EU_STORE, null);
    }

    @Override
    public double charge(ItemStack stack, double amount, int tier, boolean ignoreTfrRate, boolean simulate) {
        final EuStore store = stack.getCapability(TconEvoCaps.EU_STORE, null);
        if (store == null || tier < store.getEuTier()) return 0D;
        return store.injectEu(amount, ignoreTfrRate, !simulate);
    }

    @Override
    public double discharge(ItemStack stack, double amount, int tier, boolean ignoreTfrRate, boolean external, boolean simulate) {
        final EuStore store = stack.getCapability(TconEvoCaps.EU_STORE, null);
        if (store == null || (external && !store.canExtractEu()) || tier < store.getEuTier()) return 0D;
        return store.extractEu(amount, ignoreTfrRate, !simulate);
    }

    @Override
    public double getCharge(ItemStack stack) {
        final EuStore store = stack.getCapability(TconEvoCaps.EU_STORE, null);
        return store != null ? store.getEuStored() : 0D;
    }

    @Override
    public double getMaxCharge(ItemStack stack) {
        final EuStore store = stack.getCapability(TconEvoCaps.EU_STORE, null);
        return store != null ? store.getEuStoredMax() : 0D;
    }

    @Override
    public boolean canUse(ItemStack stack, double amount) {
        return getCharge(stack) >= amount;
    }

    // adapted from ic2's ElectricItemManager#use
    @Override
    public boolean use(ItemStack stack, double amount, @Nullable EntityLivingBase entity) {
        if (entity != null) {
            chargeFromArmor(stack, entity);
        }
        double transfer = discharge(stack, amount, Integer.MAX_VALUE, true, false, true);
        if (Math.abs(transfer - amount) < 1e-5D) {
            discharge(stack, amount, Integer.MAX_VALUE, true, false, false);
            if (entity != null) {
                chargeFromArmor(stack, entity);
            }
            return true;
        } else {
            return false;
        }
    }

    // adapted from ic2's ElectricItemManager#chargeFromArmor
    @Override
    public void chargeFromArmor(ItemStack stack, EntityLivingBase entity) {
        boolean transferred = false;
        for (EntityEquipmentSlot slot : ARMOUR_SLOTS) {
            ItemStack source = entity.getItemStackFromSlot(slot);
            if (!source.isEmpty()) {
                double transfer = ElectricItem.manager.discharge(
                        source, Double.POSITIVE_INFINITY, Integer.MAX_VALUE, true, true, true);
                if (transfer > 0D) {
                    transfer = charge(stack, transfer,
                            source.getItem() instanceof IElectricItem
                                    ? ((IElectricItem) source.getItem()).getTier(source) : Integer.MAX_VALUE,
                            true, false);
                    if (transfer > 0D) {
                        ElectricItem.manager.discharge(source, transfer, Integer.MAX_VALUE, true, true, false);
                        transferred = true;
                    }
                }
            }
        }
        if (transferred && entity instanceof EntityPlayer/* && IC2.platform.isSimulating()*/) { // TODO is this necessary?
            ((EntityPlayer) entity).openContainer.detectAndSendChanges();
        }
    }

    @Nullable
    @Override
    public String getToolTip(ItemStack stack) {
        final EuStore store = stack.getCapability(TconEvoCaps.EU_STORE, null);
        if (store == null) return null;
        final double stored = store.getEuStored(), max = store.getEuStoredMax();
        return String.format("%s%s / %s",
                CustomFontColor.encodeColor(Color.HSBtoRGB(0.33F * (float) (stored / max), 1F, 0.67F)),
                NumberFormatHelperKt.toStringSI(stored, "EU"),
                NumberFormatHelperKt.toStringSI(max, "EU"));
    }

    @Override
    public int getTier(ItemStack stack) {
        final EuStore store = stack.getCapability(TconEvoCaps.EU_STORE, null);
        return store != null ? store.getEuTier() : 0;
    }

}
