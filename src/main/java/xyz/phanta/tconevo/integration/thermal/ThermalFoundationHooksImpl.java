package xyz.phanta.tconevo.integration.thermal;

import cofh.thermalfoundation.init.TFFluids;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import slimeknights.tconstruct.library.TinkerRegistry;
import xyz.phanta.tconevo.TconEvoConfig;

public class ThermalFoundationHooksImpl extends ThermalFoundationHooks {

    @Override
    public void onPostInit(FMLPostInitializationEvent event) {
        if (TconEvoConfig.moduleThermalSeries.fuelPyrotheumBurnTime > 0) {
            TinkerRegistry.registerSmelteryFuel(new FluidStack(TFFluids.fluidPyrotheum, 50),
                    TconEvoConfig.moduleThermalSeries.fuelPyrotheumBurnTime);
        }
    }

}
