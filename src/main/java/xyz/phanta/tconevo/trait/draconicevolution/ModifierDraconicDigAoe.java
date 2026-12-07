package xyz.phanta.tconevo.trait.draconicevolution;

import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import slimeknights.tconstruct.library.Util;
import slimeknights.tconstruct.library.events.TinkerToolEvent;
import slimeknights.tconstruct.library.tinkering.Category;
import xyz.phanta.tconevo.TconEvoConsts;
import xyz.phanta.tconevo.TconEvoMod;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.integration.draconicevolution.DraconicHooks;

import java.util.function.Consumer;

public class ModifierDraconicDigAoe extends ModifierDraconic {

    private static final String CONFIG_KEY_AOE = TconEvoConsts.MOD_ID + ".bonusDigAoe";
    private static final String CONFIG_KEY_DEPTH = TconEvoConsts.MOD_ID + ".bonusDigDepth";

    public ModifierDraconicDigAoe() {
        super(NameConst.MOD_DRACONIC_DIG_AOE, Category.AOE);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onDigAoe(TinkerToolEvent.ExtraBlockBreak event) {
        if (!TconEvoMod.PROXY.getPlayerStateHandler().isPlayerAttacking(event.player)) {
            final int tier = getDraconicTier(event.itemStack);
            if (tier > 0) {
                final int aoe = getDigAoe(event.itemStack, tier) * 2;
                event.width += aoe;
                event.height += aoe;
                event.depth += getDigDepth(event.itemStack, tier);
            }
        }
    }

    @Override
    public void getDraconicConfig(final int tier, final Consumer<IItemConfigField> registry) {
        final int maxAoe = getMaxDigAoe(tier);
        DraconicHooks.INSTANCE.addItemConfigInt(registry, CONFIG_KEY_AOE, maxAoe, 0, maxAoe,
                Util.translate(LOC_CONFIG, getIdentifier() + ".aoe"));
        final int maxDepth = getMaxDigDepth(tier);
        DraconicHooks.INSTANCE.addItemConfigInt(registry, CONFIG_KEY_DEPTH, maxDepth, 0, maxDepth,
                Util.translate(LOC_CONFIG, getIdentifier() + ".depth"));
    }

    private static int getMaxDigAoe(final int tier) {
        return tier;
    }

    private static int getDigAoe(final ItemStack stack, final int tier) {
        return MathHelper.clamp(DraconicHooks.INSTANCE.getItemConfigInt(stack, CONFIG_KEY_AOE), 0, getMaxDigAoe(tier));
    }

    private static int getMaxDigDepth(final int tier) {
        return Math.max(tier - 1, 0);
    }

    private static int getDigDepth(final ItemStack stack, final int tier) {
        return MathHelper.clamp(
                DraconicHooks.INSTANCE.getItemConfigInt(stack, CONFIG_KEY_DEPTH), 0, getMaxDigDepth(tier));
    }

}
