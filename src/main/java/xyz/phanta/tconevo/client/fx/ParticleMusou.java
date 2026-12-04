package xyz.phanta.tconevo.client.fx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import st.evening.mc.prelude.api.util.math.MathsHelper;
import st.evening.mc.prelude.api.util.render.RenderingHelper;
import st.evening.mc.prelude.api.util.render.gui.GuiRenderHelper;
import xyz.phanta.tconevo.TconEvoConsts;
import xyz.phanta.tconevo.client.handler.DelayedRenderHandler;

public class ParticleMusou extends Particle implements DelayedRenderHandler.Renderer {

    private static final ResourceLocation SLASH_TEXTURE = new ResourceLocation(TconEvoConsts.MOD_ID, "textures/fx/slash.png");
    private static final int MAX_AGE = 12;
    private static final double DV = 1F / 6F;

    private final boolean noDepth;

    public ParticleMusou(final World world, final double posX, final double posY, final double posZ,
                         final float red, final float green, final float blue,
                         final float size, final boolean noDepth) {
        super(world, posX, posY, posZ);
        this.particleRed = red;
        this.particleGreen = green;
        this.particleBlue = blue;
        this.particleScale = size;
        this.noDepth = noDepth;
        this.particleAngle = rand.nextFloat() * (2F * MathsHelper.PI_F);
    }

    @Override
    public void onUpdate() {
        if (particleAge > MAX_AGE) {
            setExpired();
            return;
        }
        particleAge++;
    }

    @Override
    public int getFXLayer() {
        return 3;
    }

    @Override
    public void renderParticle(final BufferBuilder buffer, final Entity entityIn, final float partialTicks,
                               final float rotationX, final float rotationZ, final float rotationYZ,
                               final float rotationXY, final float rotationXZ) {
        DelayedRenderHandler.INSTANCE.enqueueDelayedRender(this);
    }

    @Override
    public void doDelayedRender(final float partialTicks) {
        final float a = 1F - (particleAge + partialTicks) / MAX_AGE;
        if (a <= 0F) return;
        GlStateManager.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.color(particleRed * a, particleGreen * a, particleBlue * a, 1F);
        final float prevLightmapX = OpenGlHelper.lastBrightnessX;
        final float prevLightmapY = OpenGlHelper.lastBrightnessY;
        RenderingHelper.INSTANCE.setLightmapCoords(240F, 240F);

        Minecraft.getMinecraft().renderEngine.bindTexture(SLASH_TEXTURE);
        final float sqrtScaleFactor = 1.2F - a * 0.2F;
        final double radius = particleScale * (sqrtScaleFactor * sqrtScaleFactor);
        @SuppressWarnings("IntegerDivisionInFloatingPointContext") final double v = DV * (particleAge / 2);
        GlStateManager.pushMatrix();
        GlStateManager.translate(posX - interpPosX, posY - interpPosY, posZ - interpPosZ);
        RenderingHelper.INSTANCE.rotateBillboard();
        GlStateManager.rotate(particleAngle * MathsHelper.R2D_F, 0F, 0F, 1F);
        if (noDepth) {
            GlStateManager.disableDepth();
            GuiRenderHelper.INSTANCE.drawTexturedQuad(-radius, -radius, radius, radius, 0D, v, 1D, v + DV);
            GlStateManager.enableDepth();
        } else {
            GuiRenderHelper.INSTANCE.drawTexturedQuad(-radius, -radius, radius, radius, 0D, v, 1D, v + DV);
        }
        GlStateManager.popMatrix();

        RenderingHelper.INSTANCE.setLightmapCoords(prevLightmapX, prevLightmapY);
        GlStateManager.color(1F, 1F, 1F, 1F);
    }

}
