package xyz.phanta.tconevo.block;

import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.IPlantable;
import org.jspecify.annotations.Nullable;
import slimeknights.tconstruct.world.TinkerWorld;
import st.evening.mc.prelude.api.item.CustomModelItem;
import xyz.phanta.tconevo.init.TconEvoBlocks;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class BlockEarthMaterial extends BlockTconEvoEnum<BlockEarthMaterial.Type> {

    public static final PropertyEnum<Type> TYPE = PropertyEnum.create("type", Type.class);

    public BlockEarthMaterial() {
        super(Material.SAND);
        setHardness(3F);
        setDefaultSlipperiness(0.8F);
        setSoundType(SoundType.SAND);
        setHarvestLevel("shovel", -1);
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, TYPE);
    }

    @Override
    public Class<Type> getEnumType() {
        return Type.class;
    }

    @Override
    public PropertyEnum<Type> getPropVariant() {
        return TYPE;
    }

    @Override
    public List<Type> getVariants() {
        return Type.VALUE_LIST;
    }

    @Override
    public @Nullable ItemBlock createBlockItem() {
        return new ItemBlockEarthMaterial(this);
    }

    @Override
    public void onEntityWalk(World world, BlockPos pos, Entity entity) {
        // add a switch here later, once there are more types
        entity.motionX *= 0.4;
        entity.motionZ *= 0.4;
        if (entity instanceof EntityLivingBase) {
            ((EntityLivingBase) entity).addPotionEffect(new PotionEffect(MobEffects.WEAKNESS, 1));
        }
    }

    @Override
    public boolean canSustainPlant(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing direction, IPlantable plantable) {
        // add a switch here later, once there are more types
        return plantable.getPlantType(world, pos) == TinkerWorld.slimePlantType;
    }

    public enum Type implements IStringSerializable {

        PINK_SLIMY_MUD;

        public static final Type[] VALUES = values();
        public static final List<Type> VALUE_LIST = Arrays.asList(VALUES);

        public static Type getForMeta(int meta) {
            return (meta >= 0 && meta < VALUES.length) ? VALUES[meta] : PINK_SLIMY_MUD;
        }

        public static Type getForStack(ItemStack stack) {
            return getForMeta(stack.getMetadata());
        }

        @Override
        public String getName() {
            return name().toLowerCase();
        }

        public int getMeta() {
            return ordinal();
        }

        public ItemStack newStack(int count) {
            return new ItemStack(TconEvoBlocks.EARTH_MATERIAL, count, getMeta());
        }

    }

    private static class ItemBlockEarthMaterial extends ItemBlock implements CustomModelItem {

        ItemBlockEarthMaterial(BlockEarthMaterial block) {
            super(block);
            setHasSubtypes(true);
        }

        @Override
        public void registerItemModels() {
            final ResourceLocation regName = Objects.requireNonNull(getRegistryName());
            final String domain = regName.getNamespace(), path = regName.getPath();
            for (int i = 0; i < Type.VALUES.length; i++) {
                ModelLoader.setCustomModelResourceLocation(this, i, new ModelResourceLocation(
                        new ResourceLocation(domain, path + "/" + Type.VALUES[i].getName()), "inventory"));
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
