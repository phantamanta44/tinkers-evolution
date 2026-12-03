package xyz.phanta.tconevo.capability;

import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import org.jspecify.annotations.Nullable;
import xyz.phanta.tconevo.init.TconEvoCaps;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public abstract class PowerWrapper {

    public static final double RF_PER_EU = 2.5D;

    private static @Nullable Map<Capability<?>, Function<ICapabilityProvider, @Nullable PowerWrapper>> wrapperFactories = null;

    private static @Nullable Function<ICapabilityProvider, @Nullable PowerWrapper> getFactory(ICapabilityProvider obj) {
        if (wrapperFactories == null) {
            wrapperFactories = new HashMap<>();
            wrapperFactories.put(CapabilityEnergy.ENERGY, c -> {
                final IEnergyStorage store = c.getCapability(CapabilityEnergy.ENERGY, null);
                return store != null ? new Fluxed(store) : null;
            });
            wrapperFactories.put(TconEvoCaps.EU_STORE, c -> {
                final EuStore store = c.getCapability(TconEvoCaps.EU_STORE, null);
                return store != null ? new Electric(store) : null;
            });
        }
        for (Map.Entry<Capability<?>, Function<ICapabilityProvider, PowerWrapper>> entry : wrapperFactories.entrySet()) {
            if (obj.hasCapability(entry.getKey(), null)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public static @Nullable PowerWrapper wrap(ICapabilityProvider obj) {
        Function<ICapabilityProvider, @Nullable PowerWrapper> factory = getFactory(obj);
        return factory != null ? factory.apply(obj) : null;
    }

    public static boolean isPowered(ICapabilityProvider obj) {
        return getFactory(obj) != null;
    }

    public abstract int getEnergy();

    public abstract int getEnergyMax();

    public abstract int inject(int amount, boolean commit, boolean ignoreTfrRate);

    public abstract int extract(int amount, boolean commit, boolean ignoreTfrRate);

    public boolean consume(int amount, EntityLivingBase user, boolean commit) {
        return extract(amount, commit, true) >= amount;
    }

    private static class Fluxed extends PowerWrapper {

        private final IEnergyStorage energy;

        Fluxed(IEnergyStorage energy) {
            this.energy = energy;
        }

        @Override
        public int getEnergy() {
            return energy.getEnergyStored();
        }

        @Override
        public int getEnergyMax() {
            return energy.getMaxEnergyStored();
        }

        @Override
        public int inject(int amount, boolean commit, boolean ignoreTfrRate) {
            return energy instanceof RatedEnergyStorage
                    ? ((RatedEnergyStorage) energy).receiveEnergy(amount, !commit, ignoreTfrRate)
                    : energy.receiveEnergy(amount, !commit);
        }

        @Override
        public int extract(int amount, boolean commit, boolean ignoreTfrRate) {
            return energy instanceof RatedEnergyStorage
                    ? ((RatedEnergyStorage) energy).extractEnergy(amount, !commit, ignoreTfrRate)
                    : energy.extractEnergy(amount, !commit);
        }

    }

    private static class Electric extends PowerWrapper {

        private final EuStore energy;

        Electric(EuStore energy) {
            this.energy = energy;
        }

        @Override
        public int getEnergy() {
            return (int) Math.floor(energy.getEuStored() * RF_PER_EU);
        }

        @Override
        public int getEnergyMax() {
            return (int) Math.ceil(energy.getEuStoredMax() * RF_PER_EU);
        }

        @Override
        public int inject(int amount, boolean commit, boolean ignoreTfrRate) {
            return (int) Math.ceil(energy.injectEu(amount / RF_PER_EU, ignoreTfrRate, commit) * RF_PER_EU);
        }

        @Override
        public int extract(int amount, boolean commit, boolean ignoreTfrRate) {
            return (int) Math.floor(energy.extractEu(amount / RF_PER_EU, ignoreTfrRate, commit) * RF_PER_EU);
        }

        @Override
        public boolean consume(int amount, EntityLivingBase user, boolean commit) {
            return energy.consumeEu(amount / RF_PER_EU, user, commit);
        }

    }

}
