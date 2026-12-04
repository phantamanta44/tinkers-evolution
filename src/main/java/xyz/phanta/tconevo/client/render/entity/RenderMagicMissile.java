package xyz.phanta.tconevo.client.render.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import org.jspecify.annotations.Nullable;
import st.evening.mc.prelude.api.util.math.MathsHelper;
import st.evening.mc.prelude.api.util.render.RenderingHelper;
import st.evening.mc.prelude.api.util.render.gui.GuiRenderHelper;
import xyz.phanta.tconevo.TconEvoConsts;
import xyz.phanta.tconevo.client.handler.DelayedRenderHandler;
import xyz.phanta.tconevo.entity.EntityMagicMissile;

// adapted from ALGANE's RenderShockOrb, under the JSON license
// https://github.com/phantamanta44/algane/blob/1.12/src/main/java/xyz/phanta/algane/client/renderer/RenderShockOrb.java
public class RenderMagicMissile extends Render<EntityMagicMissile> {

    private static final ResourceLocation TEX_MAGIC_MISSILE =
            new ResourceLocation(TconEvoConsts.MOD_ID, "textures/entity/magic_missile.png");

    public RenderMagicMissile(RenderManager renderManager) {
        super(renderManager);
    }

    @Override
    public void doRender(final EntityMagicMissile entity, final double x, final double y, final double z,
                         final float entityYaw, final float unused) {
        DelayedRenderHandler.INSTANCE.enqueueDelayedRender(partialTicks -> {
            bindTexture(TEX_MAGIC_MISSILE);
            final float prevLightmapX = OpenGlHelper.lastBrightnessX;
            final float prevLightmapY = OpenGlHelper.lastBrightnessY;
            RenderingHelper.INSTANCE.setLightmapCoords(240F, 240F);
            GlStateManager.blendFunc(
                    GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            RenderingHelper.INSTANCE.setColourRgb(entity.getColour(), 1F);

            GlStateManager.pushMatrix();
            GlStateManager.translate(x, y, z);
            RenderingHelper.INSTANCE.rotateBillboard();
            GlStateManager.rotate(
                    entity.getRenderSpinOffset() + (entity.ticksExisted + partialTicks) * (45F / MathsHelper.PI_F),
                    0F, 0F, 1F);
            GuiRenderHelper.INSTANCE.drawTexturedQuad(-0.5D, -0.5D, 0.5D, 0.5D, 0D, 0D, 1D, 1D);
            GlStateManager.popMatrix();

            GlStateManager.color(1F, 1F, 1F, 1F);
            GlStateManager.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
            RenderingHelper.INSTANCE.setLightmapCoords(prevLightmapX, prevLightmapY);
        });
    }

    @Nullable
    @Override
    protected ResourceLocation getEntityTexture(EntityMagicMissile entity) {
        return null;
    }

}
