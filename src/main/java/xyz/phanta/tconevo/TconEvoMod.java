package xyz.phanta.tconevo;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xyz.phanta.tconevo.artifact.Artifact;
import xyz.phanta.tconevo.command.CommandTconEvo;
import xyz.phanta.tconevo.init.TconEvoPartTypes;
import xyz.phanta.tconevo.item.ItemMaterial;

@Mod(modid = TconEvoConsts.MOD_ID, version = TconEvoConsts.VERSION, useMetadata = true)
public class TconEvoMod {

    @Deprecated
    public static final String MOD_ID = TconEvoConsts.MOD_ID;

    @Mod.Instance(TconEvoConsts.MOD_ID)
    @SuppressWarnings("NotNullFieldNotInitialized")
    public static TconEvoMod INSTANCE;

    @SidedProxy(
            clientSide = "xyz.phanta.tconevo.client.ClientProxy",
            serverSide = "xyz.phanta.tconevo.CommonProxy")
    @SuppressWarnings("NotNullFieldNotInitialized")
    public static CommonProxy PROXY;

    public static final Logger LOGGER = LogManager.getLogger(TconEvoConsts.MOD_ID);

    static {
        FluidRegistry.enableUniversalBucket(); // "Actually just call it statically in your mod class."
    }

    public static final CreativeTabs creativeTab = new CreativeTabs(TconEvoConsts.MOD_ID) {
        @Override
        public ItemStack createIcon() {
            return ItemMaterial.Type.COALESCENCE_MATRIX.newStack(1);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public void displayAllRelevantItems(NonNullList<ItemStack> items) {
            super.displayAllRelevantItems(items);
            for (Artifact<?> artifact : PROXY.getArtifactRegistry().getAllArtifacts()) {
                if (artifact.isValid()) {
                    items.add(artifact.newStack());
                }
            }
        }
    };

    private final SimpleNetworkWrapper networkHandler = new SimpleNetworkWrapper(TconEvoConsts.MOD_ID);

    public TconEvoMod() {
        TconEvoPartTypes.init(); // this needs to be called as soon as possible
    }

    public SimpleNetworkWrapper getNetworkHandler() {
        return networkHandler;
    }

    @Mod.EventHandler
    public void onPreInit(FMLPreInitializationEvent event) {
        PROXY.onPreInit(event);
    }

    @Mod.EventHandler
    public void onInit(FMLInitializationEvent event) {
        PROXY.onInit(event);
    }

    @Mod.EventHandler
    public void onImcReceived(FMLInterModComms.IMCEvent event) {
        PROXY.onImcReceived(event);
    }

    @Mod.EventHandler
    public void onPostInit(FMLPostInitializationEvent event) {
        PROXY.onPostInit(event);
    }

    @Mod.EventHandler
    public void onServerStarting(FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandTconEvo());
    }

}
