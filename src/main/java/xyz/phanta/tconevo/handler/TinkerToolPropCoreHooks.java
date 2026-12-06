package xyz.phanta.tconevo.handler;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import slimeknights.tconstruct.library.tools.ToolCore;
import slimeknights.tconstruct.library.utils.ToolHelper;
import xyz.phanta.tconevo.integration.conarm.ConArmHooks;

public class TinkerToolPropCoreHooks {

    // not binary-compatible with the old coremod!
    public static boolean damageItem(ItemStack stack, int amount, EntityLivingBase wielder) {
        if (stack.getItem() instanceof ToolCore) {
            ToolHelper.damageTool(stack, amount, wielder);
            return true;
        } else if (ConArmHooks.INSTANCE.isTinkerArmour(stack)) {
            ConArmHooks.INSTANCE.damageArmour(stack, amount, wielder);
            return true;
        } else {
            return false;
        }
    }

    // more or less copied from ForgeHooks::isToolEffective, but uses a passed-in state instead of checking the world
    // extraneous args are there for backwards compatibility
    // (this was originally called by a coremod, and it was easier to pass them than to drop them from the stack)
    public static boolean isToolEffective(IBlockAccess world, BlockPos pos, ItemStack stack, IBlockState state) {
        for (String toolClass : stack.getItem().getToolClasses(stack)) {
            if (state.getBlock().isToolEffective(toolClass, state)) {
                return true;
            }
        }
        return false;
    }

}
