package xyz.phanta.tconevo.init;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.registries.IForgeRegistry;
import slimeknights.tconstruct.tools.TinkerTools;
import st.evening.mc.prelude.api.block.CustomItemBlock;
import st.evening.mc.prelude.api.item.CustomModelItem;
import xyz.phanta.tconevo.TconEvoConsts;
import xyz.phanta.tconevo.TconEvoMod;
import xyz.phanta.tconevo.block.BlockEarthMaterial;
import xyz.phanta.tconevo.block.BlockMetal;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.item.ItemMetal;

import java.util.Arrays;
import java.util.Objects;

@GameRegistry.ObjectHolder(TconEvoConsts.MOD_ID)
@Mod.EventBusSubscriber(modid = TconEvoConsts.MOD_ID)
public class TconEvoBlocks {

    public static final BlockEarthMaterial EARTH_MATERIAL = init(NameConst.BLOCK_EARTH_MATERIAL, new BlockEarthMaterial());
    public static final BlockMetal METAL_BLOCK = init(NameConst.BLOCK_METAL, new BlockMetal());

    private static <T extends Block> T init(final String name, final T block) {
        block.setRegistryName(new ResourceLocation(TconEvoConsts.MOD_ID, name));
        block.setTranslationKey(TconEvoConsts.MOD_ID + ":" + name);
        block.setCreativeTab(TconEvoMod.creativeTab);
        return block;
    }

    @SubscribeEvent
    public static void onRegisterBlocks(final RegistryEvent.Register<Block> event) {
        final IForgeRegistry<Block> reg = event.getRegistry();
        reg.register(EARTH_MATERIAL);
        reg.register(METAL_BLOCK);
    }

    @SubscribeEvent
    public static void onRegisterItems(final RegistryEvent.Register<Item> event) {
        final IForgeRegistry<Item> reg = event.getRegistry();
        registerBlockItem(reg, EARTH_MATERIAL);
        registerBlockItem(reg, METAL_BLOCK);
    }

    private static <B extends Block & CustomItemBlock> void registerBlockItem(final IForgeRegistry<Item> reg, final B block) {
        final ItemBlock item = block.createBlockItem();
        if (item == null) return;
        item.setRegistryName(Objects.requireNonNull(block.getRegistryName()));
        reg.register(item);
    }

    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void onRegisterModels(final ModelRegistryEvent event) {
        registerItemModels(EARTH_MATERIAL);
        registerItemModels(METAL_BLOCK);
    }

    @SideOnly(Side.CLIENT)
    private static void registerItemModels(final Block block) {
        final Item item = Item.getItemFromBlock(block);
        if (item instanceof CustomModelItem) {
            ((CustomModelItem) item).registerItemModels();
        }
    }

    // must set higher priority so that this handler runs before conarm's
    // this ensures we've registered our tool forge blocks before it tries to pull armour forge blocks from the list
    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onRegisterRecipes(final RegistryEvent.Register<IRecipe> event) {
        IForgeRegistry<IRecipe> registry = event.getRegistry();
        for (ItemMetal.Type type : ItemMetal.Type.VALUES) {
            TinkerTools.registerToolForgeBlock(registry, "block" + type.oreName);
        }
        for (String oreName : Arrays.asList(
                // botania
                "Manasteel", "Terrasteel", "ElvenElementium",
                // draconic evolution
                "Draconium", "DraconiumAwakened",
                // industrialcraft 2
                "Iridium",
                // mekanism
                "Osmium", "RefinedGlowstone", "RefinedObsidian",
                // project: e
                "DarkMatter", "RedMatter",
                // redstone arsenal/repository
                "ElectrumFlux", "GelidEnderium",
                // thaumcraft
                "Thaumium", "Void", "Brass",
                // thermal series
                "Nickel", "Platinum", "Invar", "Constantan", "Signalum", "Lumium", "Enderium")) {
            TinkerTools.registerToolForgeBlock(registry, "block" + oreName);
        }
    }

}
