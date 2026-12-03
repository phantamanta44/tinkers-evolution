package xyz.phanta.tconevo.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.NonNullList;
import st.evening.mc.prelude.api.block.CustomItemBlock;
import st.evening.mc.prelude.api.block.prefab.BlockEnum;
import st.evening.mc.prelude.api.block.prefab.BlockEnumIfc;

public abstract class BlockTconEvoEnum<E extends Enum<E> & IStringSerializable> extends Block implements BlockEnum<E>, CustomItemBlock {

    // not using PrefabBlockEnum directly for backwards-compatibility with properties being named "type"... bleh
    private final BlockEnumIfc.Delegate<E, BlockTconEvoEnum<E>> delegate = new BlockEnumIfc.Delegate<>(this);

    public BlockTconEvoEnum(final Material material) {
        super(material);
    }

    @Override
    protected abstract BlockStateContainer createBlockState();

    @Override
    @SuppressWarnings("deprecation")
    public IBlockState getStateFromMeta(final int meta) {
        return delegate.getStateFromMeta(meta);
    }

    @Override
    public int getMetaFromState(final IBlockState state) {
        return delegate.getMetaFromState(state);
    }

    @Override
    public int damageDropped(final IBlockState state) {
        return delegate.damageDropped(state);
    }

    @Override
    public void getSubBlocks(final CreativeTabs item, final NonNullList<ItemStack> items) {
        delegate.getSubBlocks(item, items);
    }
}
