package xyz.phanta.tconevo.integration.botania;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import st.evening.mc.prelude.api.item.CustomModelItem;

// dummy item that acts as a stand-in mana-giver item for the purpose of ManaItemHandler
// originally this was supposed to implement IManaItem, but that turned out to be unnecessary
// now this item mostly just exists to prevent old worlds from display annoying missing registry entry errors
public class ItemManaGiver extends Item implements CustomModelItem {

    public ItemManaGiver() {
        setMaxStackSize(1);
    }

    @Override
    public void getSubItems(CreativeTabs tab, NonNullList<ItemStack> items) {
        // NO-OP
    }

    @Override
    public void registerItemModels() {
        ModelLoader.setCustomModelResourceLocation(this, 0,
                new ModelResourceLocation(new ResourceLocation("minecraft", "barrier"), "inventory"));
    }

}
