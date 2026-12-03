package xyz.phanta.tconevo.block;

import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.client.model.ModelLoader;
import org.jspecify.annotations.Nullable;
import st.evening.mc.prelude.api.item.CustomModelItem;
import xyz.phanta.tconevo.item.ItemMetal;

import java.util.List;
import java.util.Objects;

public class BlockMetal extends BlockTconEvoEnum<ItemMetal.Type> {

    public static final PropertyEnum<ItemMetal.Type> TYPE = PropertyEnum.create("type", ItemMetal.Type.class);

    public BlockMetal() {
        super(Material.IRON);
        setHardness(5F);
        setResistance(10F);
        setSoundType(SoundType.METAL);
        setHarvestLevel("pickaxe", -1);
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, TYPE);
    }

    @Override
    public Class<ItemMetal.Type> getEnumType() {
        return ItemMetal.Type.class;
    }

    @Override
    public PropertyEnum<ItemMetal.Type> getPropVariant() {
        return TYPE;
    }

    @Override
    public List<ItemMetal.Type> getVariants() {
        return ItemMetal.Type.VALUE_LIST;
    }

    @Override
    public @Nullable ItemBlock createBlockItem() {
        return new ItemBlockMetal(this);
    }

    @Override
    public boolean isBeaconBase(IBlockAccess worldObj, BlockPos pos, BlockPos beacon) {
        return true;
    }

    public ItemMetal.Type getTypeFromMeta(int meta) {
        return (meta >= 0 && meta < ItemMetal.Type.VALUES.length) ? ItemMetal.Type.VALUES[meta] : ItemMetal.Type.WYVERN_METAL;
    }

    public ItemMetal.Type getTypeFromStack(ItemStack stack) {
        return getTypeFromMeta(stack.getMetadata());
    }

    public ItemStack newStack(ItemMetal.Type type, int count) {
        return new ItemStack(this, count, type.ordinal());
    }

    public static class ItemBlockMetal extends ItemBlock implements CustomModelItem {

        ItemBlockMetal(BlockMetal block) {
            super(block);
        }

        @Override
        public void registerItemModels() {
            final ResourceLocation regName = Objects.requireNonNull(getRegistryName());
            final String domain = regName.getNamespace(), path = regName.getPath();
            for (int i = 0; i < ItemMetal.Type.VALUES.length; i++) {
                ModelLoader.setCustomModelResourceLocation(this, i, new ModelResourceLocation(
                        new ResourceLocation(domain, path + "/" + ItemMetal.Type.VALUES[i].getName()), "inventory"));
            }
        }

        @Override
        public int getMetadata(final int damage) {
            return damage;
        }

        @Override
        public String getTranslationKey(final ItemStack stack) {
            return super.getTranslationKey(stack) + stack.getMetadata();
        }

    }

}
