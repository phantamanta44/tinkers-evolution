package xyz.phanta.tconevo.integration.botania;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Optional;

public abstract class BotaniaHooks implements IntegrationHooks {

    public static final String MOD_ID = "botania";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static BotaniaHooks INSTANCE = new Noop();

    public abstract Optional<ItemStack> getItemAncientWillAhrim();

    public abstract Optional<ItemStack> getItemAncientWillDharok();

    public abstract Optional<ItemStack> getItemAncientWillGuthan();

    public abstract Optional<ItemStack> getItemAncientWillKaril();

    public abstract Optional<ItemStack> getItemAncientWillTorag();

    public abstract Optional<ItemStack> getItemAncientWillVerac();

    public abstract boolean requestManaExactDiscounted(ItemStack stack, EntityPlayer player, int amount, boolean commit);

    public abstract int dispatchMana(ItemStack stack, EntityPlayer player, int amount, boolean commit);

    public abstract boolean dispatchManaExact(ItemStack stack, EntityPlayer player, int amount, boolean commit);

    public abstract void spawnPixie(EntityPlayer player, EntityLivingBase target);

    public abstract void spawnGaiaWrathBeam(EntityPlayer player, EnumHand hand);

    public static class Noop extends BotaniaHooks {

        @Override
        public void doRegistration() {
            new ItemManaGiver();
        }

        @Override
        public Optional<ItemStack> getItemAncientWillAhrim() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemAncientWillDharok() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemAncientWillGuthan() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemAncientWillKaril() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemAncientWillTorag() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemAncientWillVerac() {
            return Optional.empty();
        }

        @Override
        public boolean requestManaExactDiscounted(ItemStack stack, EntityPlayer player, int amount, boolean commit) {
            return false;
        }

        @Override
        public int dispatchMana(ItemStack stack, EntityPlayer player, int amount, boolean commit) {
            return 0;
        }

        @Override
        public boolean dispatchManaExact(ItemStack stack, EntityPlayer player, int amount, boolean commit) {
            return false;
        }

        @Override
        public void spawnPixie(EntityPlayer player, EntityLivingBase target) {
            // NO-OP
        }

        @Override
        public void spawnGaiaWrathBeam(EntityPlayer player, EnumHand hand) {
            // NO-OP
        }

    }

}
