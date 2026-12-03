package xyz.phanta.tconevo.integration.industrialforegoing;

import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidStack;
import org.jspecify.annotations.Nullable;
import xyz.phanta.tconevo.integration.IntegrationHooks;

public abstract class ForegoingHooks implements IntegrationHooks {

    public static final String MOD_ID = "industrialforegoing";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static ForegoingHooks INSTANCE = new Noop();

    public abstract void addFluidSieveRecipe(FluidStack fluidInput, ItemStack itemInput, ItemStack output);

    @Nullable
    public abstract EntitySlime createPinkSlime(World world);

    public static class Noop extends ForegoingHooks {

        @Override
        public void addFluidSieveRecipe(FluidStack fluidInput, ItemStack itemInput, ItemStack output) {
            // NO-OP
        }

        @Nullable
        @Override
        public EntitySlime createPinkSlime(World world) {
            return null;
        }

    }

}
