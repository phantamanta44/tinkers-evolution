package xyz.phanta.tconevo.material;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.items.ItemHandlerHelper;
import org.jspecify.annotations.Nullable;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.Util;
import st.evening.mc.prelude.api.util.game.OreDictHelper;

import java.util.List;

public enum MaterialCastType {

    INGOT(0),
    NUGGET(1),
    GEM(2),
    PLATE(3),
    GEAR(4),
    BLOCK(-1);

    private final int meta;
    @Nullable
    private ItemStack castStack;

    MaterialCastType(int meta) {
        this.meta = meta;
        this.castStack = meta < 0 ? ItemStack.EMPTY : null;
    }

    public ItemStack getCast() {
        if (castStack == null) {
            Item castItem = ForgeRegistries.ITEMS.getValue(Util.getResource("cast_custom"));
            castStack = castItem != null ? new ItemStack(castItem, 1, meta) : ItemStack.EMPTY;
        }
        return castStack;
    }

    public void registerCasting(String oreKey, Fluid fluid, int amount) {
        final List<ItemStack> stacks = OreDictHelper.INSTANCE.getOreStacks(oreKey);
        if (!stacks.isEmpty()) {
            if (this == BLOCK) {
                TinkerRegistry.registerBasinCasting(
                        ItemHandlerHelper.copyStackWithSize(stacks.get(0), 1), ItemStack.EMPTY, fluid, amount);
            } else {
                TinkerRegistry.registerTableCasting(
                        ItemHandlerHelper.copyStackWithSize(stacks.get(0), 1), getCast(), fluid, amount);
            }
        }
    }

}
