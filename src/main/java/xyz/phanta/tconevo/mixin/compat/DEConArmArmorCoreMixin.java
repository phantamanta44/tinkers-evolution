package xyz.phanta.tconevo.mixin.compat;

import c4.conarm.lib.armor.ArmorCore;
import com.brandon3055.draconicevolution.api.itemconfig.IConfigurableItem;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import xyz.phanta.tconevo.integration.draconicevolution.client.DraconicConfigCoreHooks;

@Mixin(ArmorCore.class)
abstract class DEConArmArmorCoreMixin implements IConfigurableItem {
    @Override
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        DraconicConfigCoreHooks.getConfigFields(stack, registry);
        return registry;
    }

    @Override
    public int getProfileCount(final ItemStack stack) {
        return 3;
    }
}
