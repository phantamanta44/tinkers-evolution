package xyz.phanta.tconevo.integration.draconicevolution;

import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import kotlin.Pair;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.SPacketAnimation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import slimeknights.tconstruct.library.modifiers.Modifier;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Optional;
import java.util.function.Consumer;

public abstract class DraconicHooks implements IntegrationHooks {

    public static final String MOD_ID = "draconicevolution";

    @Inject(value = MOD_ID, sided = true)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static DraconicHooks INSTANCE = new Noop();

    public abstract Optional<ItemStack> getItemEnderEnergyManipulator();

    public abstract Optional<ItemStack> getItemWyvernEnergyCore();

    public abstract Optional<ItemStack> getItemDraconicEnergyCore();

    public abstract Optional<ItemStack> getItemChaosShard();

    public abstract Optional<ItemStack> getItemDragonHeart();

    public abstract Optional<ItemStack> getItemReactorStabilizer();

    public abstract Optional<ItemStack> getItemWyvernCapacitor();

    public abstract Optional<ItemStack> getItemDraconicCapacitor();

    public abstract void addUpgradeRecipes(Modifier upgradeMod, String upgradeKey);

    public abstract boolean isReaperEnchantment(Enchantment ench);

    public abstract void playShieldHitEffect(EntityPlayer player, float shieldPower);

    public abstract boolean isShieldEnabled(EntityPlayer player);

    public abstract @Nullable Pair<Float, Float> applyShieldDamageModifiers(EntityPlayer victim, EntityPlayer attacker,
                                                                            float shieldPoints, float damage);

    public abstract boolean inflictEntropy(ItemStack stack, float amount);

    public abstract int burnArmourEnergy(ItemStack stack, float fraction, int minBurn, int maxBurn);

    public abstract DamageSource getChaosDamage(EntityLivingBase attacker);

    public abstract boolean isChaosDamage(DamageSource dmgSrc);

    public void playChaosEffect(World world, double x, double y, double z) {
        // only on the client
    }

    public abstract int getItemConfigInt(final ItemStack stack, final String fieldName);

    public abstract void addItemConfigInt(final Consumer<IItemConfigField> registry, final String name,
                                          final int defValue, final int minValue, final int maxValue,
                                          final String description);

    public abstract double getItemConfigDouble(final ItemStack stack, final String fieldName);

    public abstract void addItemConfigDouble(final Consumer<IItemConfigField> registry, final String name,
                                             final double defValue, final double minValue, final double maxValue,
                                             final String description);

    public static class Noop extends DraconicHooks {

        @Override
        public Optional<ItemStack> getItemEnderEnergyManipulator() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemWyvernEnergyCore() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemDraconicEnergyCore() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemChaosShard() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemDragonHeart() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemReactorStabilizer() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemWyvernCapacitor() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemDraconicCapacitor() {
            return Optional.empty();
        }

        @Override
        public void addUpgradeRecipes(Modifier upgradeMod, String upgradeKey) {
            // NO-OP
        }

        @Override
        public boolean isReaperEnchantment(Enchantment ench) {
            return false;
        }

        @Override
        public void playShieldHitEffect(EntityPlayer player, float shieldPower) {
            MinecraftServer server = player.world.getMinecraftServer();
            if (server != null) {
                server.getPlayerList().sendToAllNearExcept(
                        null, player.posX, player.posY, player.posZ, 64D, player.dimension, new SPacketAnimation(player, 5));
            } else {
                player.onEnchantmentCritical(player);
            }
            // not a proper sound, but this is a fallback that isn't supposed to be used, so oh well
            player.world.playSound(null, player.posX, player.posY, player.posZ,
                    SoundEvents.ENTITY_BLAZE_HURT, player.getSoundCategory(), 1F, 1F + 0.5F * shieldPower);
        }

        @Override
        public boolean isShieldEnabled(EntityPlayer player) {
            return true;
        }

        @Override
        public @Nullable Pair<Float, Float> applyShieldDamageModifiers(EntityPlayer victim, EntityPlayer attacker,
                                                                       float shieldPoints, float damage) {
            return null;
        }

        @Override
        public boolean inflictEntropy(ItemStack stack, float amount) {
            return false;
        }

        @Override
        public int burnArmourEnergy(ItemStack stack, float fraction, int minBurn, int maxBurn) {
            return 0;
        }

        @Override
        public DamageSource getChaosDamage(EntityLivingBase attacker) {
            return new EntityDamageSource("chaos", attacker).setDamageBypassesArmor().setDamageIsAbsolute();
        }

        @Override
        public boolean isChaosDamage(DamageSource dmgSrc) {
            return dmgSrc.damageType.equals("chaos");
        }

        @Override
        public int getItemConfigInt(final ItemStack stack, final String fieldName) {
            return Integer.MAX_VALUE;
        }

        @Override
        public void addItemConfigInt(final Consumer<IItemConfigField> registry, final String name,
                                     final int defValue, final int minValue, final int maxValue,
                                     final String description) {}

        @Override
        public double getItemConfigDouble(final ItemStack stack, final String fieldName) {
            return Double.MAX_VALUE;
        }

        @Override
        public void addItemConfigDouble(final Consumer<IItemConfigField> registry, final String name,
                                        final double defValue, final double minValue, final double maxValue,
                                        final String description) {}

    }

}
