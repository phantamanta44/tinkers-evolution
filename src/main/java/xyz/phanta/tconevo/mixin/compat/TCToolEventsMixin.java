package xyz.phanta.tconevo.mixin.compat;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.event.world.BlockEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import thaumcraft.common.lib.events.ToolEvents;
import xyz.phanta.tconevo.handler.TinkerToolPropCoreHooks;

@Mixin(value = ToolEvents.class, remap = false)
abstract class TCToolEventsMixin {
    // delegates the damaging of tools to tcon or conarm as necessary
    @WrapOperation(
            method = {
                    "playerRightClickBlock(Lnet/minecraftforge/event/entity/player/PlayerInteractEvent$RightClickBlock;)V",
                    "breakBlockEvent(Lnet/minecraftforge/event/world/BlockEvent$BreakEvent;)V",
                    "harvestBlockEvent(Lnet/minecraftforge/event/world/BlockEvent$HarvestDropsEvent;)V"
            },
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/item/ItemStack;damageItem(ILnet/minecraft/entity/EntityLivingBase;)V"
            )
    )
    private static void damageItem(final ItemStack instance, final int amount, final EntityLivingBase entityIn,
                                   final Operation<Void> original) {
        if (!TinkerToolPropCoreHooks.damageItem(instance, amount, entityIn)) {
            original.call(instance, amount, entityIn);
        }
    }

    // thaumcraft calls ForgeHooks::isToolEffective to check if the tool is effective on the broken block for harvesting
    // however, the block is already gone by the time the event is posted, so this check always fails
    // this makes some infusion enchantments unusable with tinkers' tools, so we work around it with this mixin
    @Redirect(
            method = "harvestBlockEvent(Lnet/minecraftforge/event/world/BlockEvent$HarvestDropsEvent;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraftforge/common/ForgeHooks;isToolEffective(Lnet/minecraft/world/IBlockAccess;" +
                            "Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/item/ItemStack;)Z"
            )
    )
    private static boolean harvestBlockEvent_isToolEffective(final IBlockAccess world, final BlockPos pos,
                                                             final ItemStack stack,
                                                             final BlockEvent.HarvestDropsEvent event) {
        return TinkerToolPropCoreHooks.isToolEffective(world, pos, stack, event.getState());
    }
}
