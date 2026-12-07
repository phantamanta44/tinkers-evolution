package xyz.phanta.tconevo.integration.draconicevolution.client;

import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.utils.TagUtil;
import st.evening.mc.prelude.api.util.data.NbtHelperKt;
import xyz.phanta.tconevo.trait.draconicevolution.DraconicTieredModifier;

import java.util.function.Consumer;

public class DraconicConfigCoreHooks {
    public static void getConfigFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        final NBTTagList modTags = TagUtil.getModifiersTagList(stack);
        final Consumer<IItemConfigField> visitor = field -> registry.register(stack, field);
        for (int i = 0; i < modTags.tagCount(); i++) {
            final NBTTagCompound modTag = modTags.getCompoundTagAt(i);
            final String id = NbtHelperKt.getStringOrNull(modTag, "identifier");
            if (id == null) continue;
            final IModifier mod = TinkerRegistry.getModifier(id);
            if (mod instanceof DraconicTieredModifier) {
                ((DraconicTieredModifier) mod).getDraconicConfig(modTag.getInteger("level") - 1, visitor);
            }
        }
    }
}
