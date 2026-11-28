package xyz.phanta.tconevo.integration.ic2;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Optional;

public abstract class Ic2Hooks implements IntegrationHooks {

    public static final String MOD_ID = "ic2";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static Ic2Hooks INSTANCE = new Noop();

    public abstract Optional<ItemStack> getItemSolarPanel();

    public abstract float getSunlight(World world, BlockPos pos);

    public abstract boolean consumeEu(ItemStack stack, double amount, EntityLivingBase entity, boolean commit);

    public static class Noop extends Ic2Hooks {

        @Override
        public Optional<ItemStack> getItemSolarPanel() {
            return Optional.empty();
        }

        @Override
        public float getSunlight(World world, BlockPos pos) {
            return (world.getLightFor(EnumSkyBlock.SKY, pos) / 15F)
                    * Math.max(MathHelper.cos(world.getCelestialAngleRadians(1F)) * 2F + 0.2F, 0F);
        }

        @Override
        public boolean consumeEu(ItemStack stack, double amount, EntityLivingBase entity, boolean commit) {
            return false;
        }

    }

}
