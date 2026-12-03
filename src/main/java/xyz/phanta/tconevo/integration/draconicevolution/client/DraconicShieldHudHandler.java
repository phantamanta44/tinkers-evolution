package xyz.phanta.tconevo.integration.draconicevolution.client;

import com.brandon3055.draconicevolution.client.handler.HudHandler;
import com.brandon3055.draconicevolution.items.armor.ICustomArmor;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.items.IItemHandler;
import xyz.phanta.tconevo.capability.EnergyShield;
import xyz.phanta.tconevo.handler.EnergyShieldHandler;
import xyz.phanta.tconevo.integration.baubles.BaublesHooks;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DraconicShieldHudHandler {

    private static final Field fArmorStatsFadeOut = getField("armorStatsFadeOut");
    private static final Field fShowShieldHud = getField("showShieldHud");
    private static final Field fMaxShieldPoints = getField("maxShieldPoints");
    private static final Field fShieldPoints = getField("shieldPoints");
    private static final Field fShieldPercentCharge = getField("shieldPercentCharge");
    private static final Field fShieldEntropy = getField("shieldEntropy");
    private static final Field fRfCharge = getField("rfCharge");
    private static final Field fRfTotal = getField("rfTotal");

    private static Field getField(final String name) {
        try {
            final Field field = HudHandler.class.getDeclaredField(name);
            field.setAccessible(true);
            return field;
        } catch (Exception e) {
            throw new IllegalStateException("Failed to reflect DE hud handler field: " + name, e);
        }
    }

    // stats as computed by DE
    private boolean cachedDeStats = false;
    private float deMaxShieldPoints = 0F, deShieldPoints = 0F, deShieldEntropoy = 0F;
    private long deRfTotal = 0;
    // stats as computed here
    private float augMaxShieldPoints = 0F, augShieldPoints = 0F, augShieldEntropy = 0F;
    private long augRfTotal = 0;

    // lower priority means this always runs after DE's client tick handler
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onClientTickLater(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            EntityPlayer player = Minecraft.getMinecraft().player;
            if (player == null) {
                return;
            }
            List<EnergyShield> shields = EnergyShieldHandler.collectArmourShields(player.inventory);
            if (shields.isEmpty()) {
                cachedDeStats = false;
                return;
            }
            float shieldPoints = 0F, shieldCap = 0F, entropy = 0F;
            long energy = 0L, energyCap = 0L;
            List<ItemStack> deArmour = findDeArmourPieces(player);
            // if no draconic armour is equipped, the DE hud handler stops updating these vars, so they'll have stale data
            if (!deArmour.isEmpty()) {
                try {
                    shieldPoints = fShieldPoints.getFloat(null);
                    shieldCap = fMaxShieldPoints.getFloat(null);
                    entropy = fShieldEntropy.getFloat(null);
                    energy = fRfTotal.getLong(null);
                } catch (final Exception ignored) {}
                for (ItemStack stack : deArmour) {
                    if (stack.hasCapability(CapabilityEnergy.ENERGY, null)) {
                        energyCap += Objects.requireNonNull(stack.getCapability(CapabilityEnergy.ENERGY, null)).getMaxEnergyStored();
                    }
                }
            }
            // cache DE-computed values so the hud fade-out isn't messed up
            deMaxShieldPoints = shieldCap;
            deShieldPoints = shieldPoints;
            deShieldEntropoy = entropy;
            deRfTotal = energy;
            cachedDeStats = true;
            // entropy is given as an average over all pieces
            entropy *= deArmour.size();
            for (EnergyShield shield : shields) {
                shieldPoints += shield.getShieldPoints();
                shieldCap += shield.getShieldCapacity();
                entropy += shield.getEntropy();
                energy += shield.getEnergyStored();
                energyCap += shield.getMaxEnergyStored();
            }
            entropy /= deArmour.size() + shields.size();
            try {
                if (shieldCap != augMaxShieldPoints || shieldPoints != augShieldPoints
                        || entropy != augShieldEntropy || energy != augRfTotal) {
                    fArmorStatsFadeOut.setFloat(null, 5F);
                    fShowShieldHud.setBoolean(null, true);
                } else if (fArmorStatsFadeOut.getFloat(null) > 0F) {
                    fShowShieldHud.setBoolean(null, true);
                }
                fMaxShieldPoints.setFloat(null, augMaxShieldPoints = shieldCap);
                fShieldPoints.setFloat(null, augShieldPoints = shieldPoints);
                fShieldPercentCharge.setInt(null, (int) (shieldPoints / shieldCap * 100F));
                fShieldEntropy.setFloat(null, augShieldEntropy = entropy);
                fRfCharge.setInt(null, (int) (energy / (float) energyCap * 100F));
                fRfTotal.setLong(null, augRfTotal = energy);
            } catch (final Exception ignored) {}
        }
    }

    private static List<ItemStack> findDeArmourPieces(EntityPlayer player) {
        List<ItemStack> result = new ArrayList<>();
        for (ItemStack stack : player.inventory.armorInventory) {
            if (!stack.isEmpty() && stack.getItem() instanceof ICustomArmor) {
                result.add(stack);
            }
        }
        IItemHandler baublesInv = BaublesHooks.INSTANCE.getBaublesInventory(player);
        if (baublesInv != null) {
            for (int i = 0; i < baublesInv.getSlots(); i++) {
                ItemStack stack = baublesInv.getStackInSlot(i);
                if (!stack.isEmpty() && stack.getItem() instanceof ICustomArmor) {
                    result.add(stack);
                }
            }
        }
        return result;
    }

    // higher priority means this always runs before DE's handler
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onClientTickSooner(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END && cachedDeStats) {
            // restore DE's computed values before entering its handler
            // otherwise, the hud fade time computation gets messed up
            try {
                fMaxShieldPoints.set(null, deMaxShieldPoints);
                fShieldPoints.set(null, deShieldPoints);
                fShieldEntropy.set(null, deShieldEntropoy);
                fRfTotal.set(null, deRfTotal);
            } catch (final Exception ignored) {}
        }
    }

}
