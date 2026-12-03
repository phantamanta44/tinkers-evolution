package xyz.phanta.tconevo.client.render.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import org.jspecify.annotations.Nullable;
import st.evening.mc.prelude.api.util.render.RenderingHelper;
import xyz.phanta.tconevo.TconEvoConsts;
import xyz.phanta.tconevo.TconEvoMod;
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
    public void doRender(EntityMagicMissile entity, double x, double y, double z, float entityYaw, float partialTicks) {
        DelayedRenderHandler.INSTANCE.enqueueDelayedRender(new DelayedRender(entity, x, y, z));
    }

    @Nullable
    @Override
    protected ResourceLocation getEntityTexture(EntityMagicMissile entity) {
        return null;
    }

    private class DelayedRender implements DelayedRenderHandler.Renderer {
        private final EntityMagicMissile entity;
        private final double x, y, z;

        DelayedRender(final EntityMagicMissile entity, final double x, final double y, final double z) {
            this.entity = entity;
            this.x = x;
            this.y = y;
            this.z = z;
        }

        @Override
        public void doDelayedRender(final float partialTicks) {
            bindTexture(TEX_MAGIC_MISSILE);
            final float prevLightmapX = OpenGlHelper.lastBrightnessX;
            final float prevLightmapY = OpenGlHelper.lastBrightnessY;
            RenderingHelper.INSTANCE.setLightmapCoords(240F, 240F);
            GlStateManager.blendFunc(
                    GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            RenderingHelper.INSTANCE.setColourRgb(entity.getColour(), 1F);
//            RenderUtils.renderWorldOrtho(x, y + 0.25D, z, 0.5F, 0.5F, (entity.ticksExisted + partialTicks) / 4F); // FIXME
            GlStateManager.color(1F, 1F, 1F, 1F);
            GlStateManager.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
            RenderingHelper.INSTANCE.setLightmapCoords(prevLightmapX, prevLightmapY);
        }
    }

}
