package xyz.phanta.tconevo.item;

import net.minecraft.item.ItemStack;
import st.evening.mc.prelude.api.item.prefab.PrefabItemEnum;
import xyz.phanta.tconevo.init.TconEvoItems;

public class ItemMaterial extends PrefabItemEnum<ItemMaterial.Type> {

    public ItemMaterial() {
        super(Type.class);
    }

    @Override
    public String getTranslationKey(final ItemStack stack) { // libnine behaviour for backwards-compatibility
        return super.getTranslationKey() + stack.getMetadata();
    }

    public enum Type {

        COALESCENCE_MATRIX, PINK_SLIME_CRYSTAL, ARTIFACT_UNSEALER, WIDE_LENS;

        public static final Type[] VALUES = values();

        public static Type getForMeta(int meta) {
            return (meta >= 0 && meta < VALUES.length) ? VALUES[meta] : COALESCENCE_MATRIX;
        }

        public static Type getForStack(ItemStack stack) {
            return getForMeta(stack.getMetadata());
        }

        public int getMeta() {
            return ordinal();
        }

        public ItemStack newStack(int count) {
            return new ItemStack(TconEvoItems.MATERIAL, count, getMeta());
        }

        public boolean matches(ItemStack stack) {
            return !stack.isEmpty() && stack.getItem() == TconEvoItems.MATERIAL && stack.getMetadata() == getMeta();
        }

    }

}
