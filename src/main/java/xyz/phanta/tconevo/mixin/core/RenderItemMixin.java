package xyz.phanta.tconevo.mixin.core;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.item.ItemStack;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.phanta.tconevo.client.handler.ItemStackBarCoreHooks;

@Mixin(RenderItem.class)
abstract class RenderItemMixin {
    // injects a callback for rendering custom item overlays (e.g. custom bars)
    @Inject(
            method = "renderItemOverlayIntoGUI(Lnet/minecraft/client/gui/FontRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V",
            at = @At( // somewhat less brittle than the old coremod's injection point
                    value = "FIELD",
                    opcode = Opcodes.GETFIELD,
                    target = "Lnet/minecraft/client/Minecraft;player:Lnet/minecraft/client/entity/EntityPlayerSP;",
                    ordinal = 0 // if some other mod injects another field access for some reason, don't render twice
            )
    )
    private void renderItemOverlayIntoGUI(final FontRenderer fr, final ItemStack stack, final int xPosition,
                                          final int yPosition, final String text, final CallbackInfo ci) {
        ItemStackBarCoreHooks.handleRender(stack, xPosition, yPosition);
    }
}
