package xyz.phanta.tconevo.trait.ic2;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.jspecify.annotations.Nullable;
import slimeknights.tconstruct.library.traits.AbstractTrait;
import st.evening.mc.prelude.api.util.game.ItemHelperKt;
import xyz.phanta.tconevo.TconEvoConfig;
import xyz.phanta.tconevo.TconEvoMod;
import xyz.phanta.tconevo.capability.EuStore;
import xyz.phanta.tconevo.client.event.ItemStackBarEvent;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.init.TconEvoCaps;
import xyz.phanta.tconevo.integration.ic2.Ic2Hooks;
import xyz.phanta.tconevo.trait.base.EnergeticModifier;

public class TraitElectric extends AbstractTrait implements EnergeticModifier {

    public static final int COLOUR = 0x0a00c6;

    private static final String TAG_ENERGY = "ElectricEnergy";

    public TraitElectric() {
        super(NameConst.TRAIT_ELECTRIC, COLOUR);
        TconEvoMod.PROXY.getToolCapHandler().addModifierCap(this, ElectricToolBuffer::new);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @Override
    public EnergyType getEnergyType() {
        return EnergyType.EU;
    }

    @Override
    public int onToolDamage(ItemStack tool, int damage, int newDamage, EntityLivingBase entity) {
        return doDamageReduction(tool, entity, newDamage, TconEvoConfig.moduleIndustrialCraft.electricToolEnergyCost);
    }

    public static int doDamageReduction(ItemStack tool, EntityLivingBase user, int damage, double unitCost) {
        if (damage > 0) {
            final EuStore store = tool.getCapability(TconEvoCaps.EU_STORE, null);
            if (store != null && store.consumeEu(damage * unitCost, user, true)) {
                return 0;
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
            event.addEuBar();
        }
    }

    public static class ElectricToolBuffer implements EuStore, ICapabilityProvider {

        private final ItemStack stack;

        public ElectricToolBuffer(ItemStack stack) {
            this.stack = stack;
        }

        @Override
        public double injectEu(double amount, boolean ignoreTfrRate, boolean commit) {
            double stored = getEuStored(), capacity = getEuStoredMax();
            double toTransfer = Math.min(amount, capacity - stored);
            if (!ignoreTfrRate) {
                double rateLimit = TconEvoConfig.moduleIndustrialCraft.electricPowerTransferDivider;
                if (rateLimit > 0D) {
                    toTransfer = Math.min(toTransfer, capacity / rateLimit);
                }
            }
            if (toTransfer > 0D && commit) {
                setEuStored(stored + toTransfer);
            }
            return toTransfer;
        }

        @Override
        public double extractEu(double amount, boolean ignoreTfrRate, boolean commit) {
            double stored = getEuStored();
            double toTransfer = Math.min(amount, stored);
            if (toTransfer > 0D && commit) {
                setEuStored(stored - toTransfer);
            }
            return toTransfer;
        }

        @Override
        public boolean consumeEu(double amount, EntityLivingBase user, boolean commit) {
            return Ic2Hooks.INSTANCE.consumeEu(stack, amount, user, commit);
        }

        @Override
        public double getEuStored() {
            final NBTTagCompound tag = ItemHelperKt.getDataTagOrNull(stack);
            return tag != null ? tag.getDouble(TAG_ENERGY) : 0D;
        }

        private void setEuStored(double amount) {
            ItemHelperKt.getOrCreateDataTag(stack).setDouble(TAG_ENERGY, amount);
        }

        @Override
        public double getEuStoredMax() {
            return TconEvoConfig.moduleIndustrialCraft.electricToolEnergyBuffer;
        }

        @Override
        public int getEuTier() {
            return TconEvoConfig.moduleIndustrialCraft.electricPowerTier;
        }

        @Override
        public boolean canExtractEu() {
            return false;
        }

        @Override
        public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == TconEvoCaps.EU_STORE;
        }

        @Override
        public @Nullable <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
            return capability == TconEvoCaps.EU_STORE ? TconEvoCaps.EU_STORE.cast(this) : null;
        }

    }

}
