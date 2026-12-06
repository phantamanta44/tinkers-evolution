package xyz.phanta.tconevo.mixin.compat;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thaumcraft.common.items.casters.CasterManager;
import xyz.phanta.tconevo.integration.thaumcraft.VisDiscountCoreHooks;

@Mixin(value = CasterManager.class, remap = false)
abstract class TCCasterManagerMixin {
    // lets us modify a player's effective vis discount
    @Inject(
            method = "getTotalVisDiscount(Lnet/minecraft/entity/player/EntityPlayer;)F",
            at = @At( // subtly different from the old coremod's injection point, but not in a way that matters
                    value = "INVOKE",
                    target = "Lbaubles/api/BaublesApi;getBaubles(Lnet/minecraft/entity/player/EntityPlayer;)Lnet/minecraft/inventory/IInventory;",
                    ordinal = 0
            )
    )
    private static void getTotalVisDiscount(final EntityPlayer player, final CallbackInfoReturnable<Float> cir,
                                            @Local(name = "total") final LocalIntRef total) {
        total.set(total.get() + VisDiscountCoreHooks.getVisDiscount(player));
    }
}
