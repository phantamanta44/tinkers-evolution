package xyz.phanta.tconevo.item;

import net.minecraft.item.ItemStack;
import net.minecraft.util.IStringSerializable;
import net.minecraftforge.fml.common.Loader;
import org.jspecify.annotations.Nullable;
import st.evening.mc.prelude.api.item.prefab.PrefabItemEnum2;
import xyz.phanta.tconevo.integration.bloodmagic.BloodMagicHooks;
import xyz.phanta.tconevo.integration.draconicevolution.DraconicHooks;
import xyz.phanta.tconevo.integration.ic2.Ic2Hooks;
import xyz.phanta.tconevo.integration.industrialforegoing.ForegoingHooks;
import xyz.phanta.tconevo.integration.thaumcraft.ThaumHooks;

import java.util.Arrays;
import java.util.List;

public class ItemMetal extends PrefabItemEnum2<ItemMetal.Type, ItemMetal.Form> {

    public ItemMetal() {
        super(Type.class, Form.class);
    }

    @Override
    public String getTranslationKey(final ItemStack stack) { // libnine behaviour for backwards-compatibility
        return super.getTranslationKey() + stack.getMetadata();
    }

    public enum Type implements IStringSerializable {

        WYVERN_METAL("WyvernMetal", DraconicHooks.MOD_ID),
        DRACONIC_METAL("DraconicMetal", DraconicHooks.MOD_ID),
        CHAOTIC_METAL("ChaoticMetal", DraconicHooks.MOD_ID),
        ESSENCE_METAL("EssenceMetal", ForegoingHooks.MOD_ID),
        PRIMAL_METAL("Primordial", ThaumHooks.MOD_ID),
        BOUND_METAL("BoundMetal", BloodMagicHooks.MOD_ID),
        SENTIENT_METAL("SentientMetal", BloodMagicHooks.MOD_ID),
        ENERGETIC_METAL("Energium", Ic2Hooks.MOD_ID),
        UNIVERSAL_METAL("UUMatter", Ic2Hooks.MOD_ID);

        public static final Type[] VALUES = values();
        public static final List<Type> VALUE_LIST = Arrays.asList(VALUES);

        public static Type getForMeta(int meta) {
            meta /= 5;
            return (meta >= 0 && meta < VALUES.length) ? VALUES[meta] : WYVERN_METAL;
        }

        public static Type getForStack(ItemStack stack) {
            return getForMeta(stack.getMetadata());
        }

        public final String oreName;

        private final @Nullable String dependentMod;
        private @Nullable Boolean enabled = null;

        Type(String oreName, @Nullable String dependentMod) {
            this.oreName = oreName;
            this.dependentMod = dependentMod;
        }

        public boolean isEnabled() {
            if (enabled == null) {
                enabled = dependentMod == null || Loader.isModLoaded(dependentMod);
            }
            return enabled;
        }

        @Override
        public String getName() {
            return name().toLowerCase();
        }

    }

    public enum Form {

        INGOT("ingot"), DUST("dust"), NUGGET("nugget"), PLATE("plate"), GEAR("gear");

        public static final Form[] VALUES = values();

        public static Form getForMeta(int meta) {
            meta %= 5;
            return (meta >= 0 && meta < VALUES.length) ? VALUES[meta] : INGOT;
        }

        public static Form getForStack(ItemStack stack) {
            return getForMeta(stack.getMetadata());
        }

        public final String orePrefix;

        Form(String orePrefix) {
            this.orePrefix = orePrefix;
        }

    }

}
