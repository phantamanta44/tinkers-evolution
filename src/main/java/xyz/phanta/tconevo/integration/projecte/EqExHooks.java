package xyz.phanta.tconevo.integration.projecte;

import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import xyz.phanta.tconevo.integration.IntegrationHooks;

public abstract class EqExHooks implements IntegrationHooks {

    public static final String MOD_ID = "projecte";

    @Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static EqExHooks INSTANCE = new Noop();

    public abstract long getEmcCapacity(ItemStack stack);

    public abstract long getEmcStored(ItemStack stack);

    public abstract long injectEmc(ItemStack stack, long amount);

    // 0 -> normal; 1 -> dark matter; 2 -> red matter
    public abstract int getDenseBlockTier(IBlockState state);

    public static class Noop extends EqExHooks {

        @Override
        public long getEmcCapacity(ItemStack stack) {
            return 0L;
        }

        @Override
        public long getEmcStored(ItemStack stack) {
            return 0L;
        }

        @Override
        public long injectEmc(ItemStack stack, long amount) {
            return 0L;
        }

        @Override
        public int getDenseBlockTier(IBlockState state) {
            return 0;
        }

    }

}
