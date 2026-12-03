package xyz.phanta.tconevo.integration.conarm;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import org.jspecify.annotations.Nullable;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.modifiers.TinkerGuiException;
import xyz.phanta.tconevo.artifact.type.ArtifactType;
import xyz.phanta.tconevo.artifact.type.ArtifactTypeArmour;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Collection;
import java.util.Collections;

public abstract class ConArmHooks implements IntegrationHooks {

    public static final String MOD_ID = "conarm";

    @Inject(value = MOD_ID, sided = true)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static ConArmHooks INSTANCE = new Noop();

    public abstract void registerModifiers();

    public abstract boolean isArmourModifierTrait(IModifier mod);

    @Nullable
    public abstract EntityEquipmentSlot getArmourType(NBTTagCompound rootTag);

    public abstract void rebuildArmour(NBTTagCompound rootTag, Item item) throws TinkerGuiException;

    public abstract boolean hasArmourModMatches(IModifier mod);

    public abstract boolean isTinkerArmour(ItemStack stack);

    public abstract void damageArmour(ItemStack stack, int amount, EntityLivingBase wearer);

    public abstract ItemStack buildArmourArtifact(ArtifactTypeArmour.Spec spec) throws ArtifactType.BuildingException;

    public abstract void addArmourXpFromDamage(ItemStack stack, float damage, EntityPlayer player);

    public abstract Collection<? extends Item> getArmourItems();

    public static class Noop extends ConArmHooks {

        @Override
        public void registerModifiers() {
            // NO-OP
        }

        @Override
        public boolean isArmourModifierTrait(IModifier mod) {
            return false;
        }

        @Nullable
        @Override
        public EntityEquipmentSlot getArmourType(NBTTagCompound rootTag) {
            return null;
        }

        @Override
        public void rebuildArmour(NBTTagCompound rootTag, Item item) {
            // NO-OP
        }

        @Override
        public boolean hasArmourModMatches(IModifier mod) {
            return false;
        }

        @Override
        public boolean isTinkerArmour(ItemStack stack) {
            return false;
        }

        @Override
        public void damageArmour(ItemStack stack, int amount, EntityLivingBase wearer) {
            // NO-OP
        }

        @Override
        public ItemStack buildArmourArtifact(ArtifactTypeArmour.Spec spec) throws ArtifactType.BuildingException {
            throw new ArtifactType.BuildingException("Construct's Armoury is not available");
        }

        @Override
        public void addArmourXpFromDamage(ItemStack stack, float damage, EntityPlayer player) {
            // NO-OP
        }

        @Override
        public Collection<? extends Item> getArmourItems() {
            return Collections.emptyList();
        }

    }

}
