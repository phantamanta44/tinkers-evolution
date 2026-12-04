package xyz.phanta.tconevo.init;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.registries.IForgeRegistry;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.tools.Pattern;
import slimeknights.tconstruct.library.tools.ToolCore;
import slimeknights.tconstruct.library.tools.ToolPart;
import slimeknights.tconstruct.tools.TinkerTools;
import xyz.phanta.tconevo.TconEvoConfig;
import xyz.phanta.tconevo.TconEvoConsts;
import xyz.phanta.tconevo.TconEvoMod;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.integration.botania.BotaniaIntItems;
import xyz.phanta.tconevo.item.ItemEdible;
import xyz.phanta.tconevo.item.ItemMaterial;
import xyz.phanta.tconevo.item.ItemMetal;
import xyz.phanta.tconevo.item.tool.ItemToolSceptre;

import java.util.Collection;

@GameRegistry.ObjectHolder(TconEvoConsts.MOD_ID)
@Mod.EventBusSubscriber(modid = TconEvoConsts.MOD_ID)
public class TconEvoItems {

    public static final ItemMaterial MATERIAL = init(NameConst.ITEM_MATERIAL, new ItemMaterial());
    public static final ItemMetal METAL = init(NameConst.ITEM_METAL, new ItemMetal());
    public static final ItemEdible EDIBLE = init(NameConst.ITEM_EDIBLE, new ItemEdible());

    // parts
    public static final ToolPart PART_ARCANE_FOCUS = init(NameConst.ITEM_PART_ARCANE_FOCUS, new ToolPart(Material.VALUE_Ingot * 9));

    // tools
    public static final ItemToolSceptre TOOL_SCEPTRE = init(NameConst.ITEM_TOOL_SCEPTRE, new ItemToolSceptre());

    private static <T extends Item> T init(final String name, final T item) {
        item.setRegistryName(new ResourceLocation(TconEvoConsts.MOD_ID, name));
        item.setTranslationKey(TconEvoConsts.MOD_ID + ":" + name);
        item.setCreativeTab(TconEvoMod.creativeTab);
        return item;
    }

    @SubscribeEvent
    public static void onRegisterItems(RegistryEvent.Register<Item> event) {
        IForgeRegistry<Item> reg = event.getRegistry();
        reg.register(MATERIAL);
        reg.register(METAL);
        reg.register(EDIBLE);

        // parts
        reg.register(PART_ARCANE_FOCUS);
        TinkerRegistry.registerStencilTableCrafting(Pattern.setTagForPart(new ItemStack(TinkerTools.pattern), PART_ARCANE_FOCUS));

        // tools
        reg.register(TOOL_SCEPTRE);

        // uh
        reg.register(BotaniaIntItems.MANA_GIVER);
    }

    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void onRegisterModels(final ModelRegistryEvent event) {
        MATERIAL.registerItemModels();
        METAL.registerItemModels();
        EDIBLE.registerItemModels();
    }

    public static void registerToolForging() {
        if (TconEvoConfig.tools.sceptreEnabled) {
            TinkerRegistry.registerToolForgeCrafting(TOOL_SCEPTRE);
        }
    }

    public static void getTools(final Collection<ToolCore> dest) {
        if (TconEvoConfig.tools.sceptreEnabled) {
            dest.add(TOOL_SCEPTRE);
        }
    }

}
