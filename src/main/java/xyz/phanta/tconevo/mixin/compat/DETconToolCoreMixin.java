package xyz.phanta.tconevo.mixin.compat;

import com.brandon3055.draconicevolution.api.itemconfig.IConfigurableItem;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import slimeknights.tconstruct.library.tools.ToolCore;
import xyz.phanta.tconevo.integration.draconicevolution.client.DraconicConfigCoreHooks;

@Mixin(ToolCore.class)
abstract class DETconToolCoreMixin implements IConfigurableItem {
    @Override
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        DraconicConfigCoreHooks.getConfigFields(stack, registry);
        return registry;
    }

    @Override
    public int getProfileCount(final ItemStack stack) {
        return 5;
    }
}
