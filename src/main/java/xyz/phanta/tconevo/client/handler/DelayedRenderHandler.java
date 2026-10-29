package xyz.phanta.tconevo.client.handler;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;
import java.util.List;

@SideOnly(Side.CLIENT)
public enum DelayedRenderHandler { // idea comes from botania: just render translucent stuff last to avoid depth issues

    INSTANCE;

    private final List<Renderer> renderQueue = new ArrayList<>();

    public void enqueueDelayedRender(final Renderer renderer) {
        renderQueue.add(renderer);
    }

    @SubscribeEvent
    public void onRenderWorldLast(final RenderWorldLastEvent event) {
        if (renderQueue.isEmpty()) return;
        GlStateManager.disableLighting(); // not intrinsic to "delayed renders" but every current impl wants it
        GlStateManager.enableBlend();
        GlStateManager.alphaFunc(GL11.GL_GREATER, 0.01F);
        GlStateManager.depthMask(false);
        final float partialTicks = event.getPartialTicks();
        for (final Renderer renderer : renderQueue) {
            renderer.doDelayedRender(partialTicks);
        }
        renderQueue.clear();
        GlStateManager.depthMask(true);
        GlStateManager.alphaFunc(GL11.GL_GREATER, 0.1F);
        GlStateManager.disableBlend();
        GlStateManager.enableLighting();
    }

    public interface Renderer {
        void doDelayedRender(float partialTicks);
    }

}
