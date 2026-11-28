package xyz.phanta.tconevo.integration.bloodmagic;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Optional;

public abstract class BloodMagicHooks implements IntegrationHooks {

    public static final String MOD_ID = "bloodmagic";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static BloodMagicHooks INSTANCE = new Noop();

    public abstract Optional<ItemStack> getItemWeakBloodShard();

    public abstract int extractLifePoints(EntityPlayer player, int amount, ItemStack consumer);

    public abstract boolean isSoulDamage(DamageSource dmgSrc);

    public abstract void handleDemonWillDrops(EntityLivingBase attacker, EntityLivingBase target, ItemStack weapon);

    public abstract DemonWillType getLargestWillType(EntityPlayer player);

    public abstract double getTotalDemonWill(EntityPlayer player, DemonWillType type);

    public abstract double extractDemonWill(EntityPlayer player, DemonWillType type, double amount);

    public abstract void applySoulSnare(EntityLivingBase entity, int duration);

    public abstract int getSoulFrayLevel(EntityLivingBase entity);

    public static class Noop extends BloodMagicHooks {

        @Override
        public Optional<ItemStack> getItemWeakBloodShard() {
            return Optional.empty();
        }

        @Override
        public int extractLifePoints(EntityPlayer player, int amount, ItemStack consumer) {
            return 0;
        }

        @Override
        public boolean isSoulDamage(DamageSource dmgSrc) {
            return false;
        }

        @Override
        public void handleDemonWillDrops(EntityLivingBase attacker, EntityLivingBase target, ItemStack weapon) {
            // NO-OP
        }

        @Override
        public DemonWillType getLargestWillType(EntityPlayer player) {
            return DemonWillType.RAW;
        }

        @Override
        public double getTotalDemonWill(EntityPlayer player, DemonWillType type) {
            return 0D;
        }

        @Override
        public double extractDemonWill(EntityPlayer player, DemonWillType type, double amount) {
            return 0D;
        }

        @Override
        public void applySoulSnare(EntityLivingBase entity, int duration) {
            // NO-OP
        }

        @Override
        public int getSoulFrayLevel(EntityLivingBase entity) {
            return -1;
        }

    }

}
