package xyz.phanta.tconevo.integration.mekanism;

import net.minecraft.item.ItemStack;
import xyz.phanta.tconevo.integration.IntegrationHooks;

import java.util.Optional;

public abstract class MekanismGensHooks implements IntegrationHooks {

    public static final String MOD_ID = "mekanismgenerators";

    @Inject(MOD_ID)
    public static MekanismGensHooks INSTANCE = new Noop();

    Optional<ItemStack> getItemSolarGen();

    Optional<ItemStack> getItemSolarGenAdv();

    public static class Noop extends MekanismGensHooks {

        @Override
        public Optional<ItemStack> getItemSolarGen() {
            return Optional.empty();
        }

        @Override
        public Optional<ItemStack> getItemSolarGenAdv() {
            return Optional.empty();
        }

    }

}
