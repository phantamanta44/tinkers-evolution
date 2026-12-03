package xyz.phanta.tconevo.mixin;

import hellfirepvp.astralsorcery.common.tile.TileAttunementAltar;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.phanta.tconevo.capability.AstralAttunable;
import xyz.phanta.tconevo.init.TconEvoCaps;

import java.util.function.Function;

@Mixin(value = TileAttunementAltar.class, remap = false)
abstract class ASTileAttunementAltarMixin {
    @Shadow
    @Mutable
    private static @Final Function<ItemStack, Boolean> crystalAcceptor;

    @Inject(
            method = "<clinit>()V",
            at = @At("TAIL")
    )
    private static void clinit(final CallbackInfo ci) {
        final Function<ItemStack, Boolean> origCrystalAcceptor = crystalAcceptor;
        crystalAcceptor = stack -> {
            if (origCrystalAcceptor.apply(stack)) return true;
            final AstralAttunable att = stack.getCapability(TconEvoCaps.ASTRAL_ATTUNABLE, null);
            return att != null && att.canAttune();
        };
    }
}
