package xyz.phanta.tconevo.integration.conarm.trait.draconicevolution;

import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import slimeknights.tconstruct.library.Util;
import xyz.phanta.tconevo.TconEvoConsts;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.integration.draconicevolution.DraconicHooks;

import java.util.function.Consumer;

public class ArmourModDraconicJumpBoost extends ArmourModDraconic {

    private static final String CONFIG_KEY = TconEvoConsts.MOD_ID + ".jumpBoost";

    public ArmourModDraconicJumpBoost() {
        super(NameConst.MOD_DRACONIC_JUMP_BOOST, EntityEquipmentSlot.FEET);
    }

    @Override
    public void onJumping(ItemStack armour, EntityPlayer player, LivingEvent.LivingJumpEvent event) {
        final int tier = getDraconicTier(armour);
        if (tier > 0) {
            player.motionY += getJumpSpeed(armour, tier) * 0.1D;
        }
    }

    @Override
    public void onFalling(ItemStack armour, EntityPlayer player, LivingFallEvent event) {
        // note that this is independent of the configured jump speed
        event.setDistance(event.getDistance() - getDraconicTier(armour) * 2F);
    }

    @Override
    public void getDraconicConfig(final int tier, final Consumer<IItemConfigField> registry) {
        final double maxValue = getMaxJumpSpeed(tier);
        DraconicHooks.INSTANCE.addItemConfigDouble(
                registry, CONFIG_KEY, maxValue, 0, maxValue, Util.translate(LOC_CONFIG, getIdentifier()));
    }

    private static double getMaxJumpSpeed(final int tier) {
        return tier * 2D;
    }

    private static double getJumpSpeed(final ItemStack stack, final int tier) {
        return MathHelper.clamp(
                DraconicHooks.INSTANCE.getItemConfigDouble(stack, CONFIG_KEY), 0, getMaxJumpSpeed(tier));
    }

}
