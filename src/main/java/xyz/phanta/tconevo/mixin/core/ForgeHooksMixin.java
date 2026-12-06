package xyz.phanta.tconevo.mixin.core;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.phanta.tconevo.handler.BlockPropCoreHooks;

@Mixin(value = ForgeHooks.class, remap = false)
abstract class ForgeHooksMixin {
    // hooks into the block hardness hook before the unbreakability check so we can make unbreakable blocks breakable
    @WrapOperation(
            method = "blockStrength(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/entity/player/EntityPlayer;" +
                    "Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)F",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/block/state/IBlockState;getBlockHardness(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)F"
            )
    )
    private static float blockStrength_getBlockHardness(final IBlockState instance, final World world,
                                                        final BlockPos blockPos, final Operation<Float> original,
                                                        final IBlockState state, final EntityPlayer player) {
        return BlockPropCoreHooks.getBlockStrength( // row row fight the powah
                original.call(instance, world, blockPos), state, player, world, blockPos);
    }
}
