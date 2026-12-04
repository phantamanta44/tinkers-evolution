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

public class ParticleGlimmer extends Particle implements DelayedRenderHandler.Renderer {

    private static final ResourceLocation GLIMMER_TEXTURE = new ResourceLocation(TconEvoConsts.MOD_ID, "textures/fx/glimmer.png");
    private static final float RADIUS = 0.07F;

    private final double motionModifier;

    public ParticleGlimmer(final World world, final double posX, final double posY, final double posZ,
                           final double velX, final double velY, final double velZ,
                           final float red, final float green, final float blue, final int ttl) {
        super(world, posX, posY, posZ);
        this.motionX = velX;
        this.motionY = velY;
        this.motionZ = velZ;
        this.particleRed = red;
        this.particleGreen = green;
        this.particleBlue = blue;
        this.particleMaxAge = ttl;
        this.particleAngle = rand.nextFloat() * (2F * MathsHelper.PI_F);
        this.motionModifier = Math.pow(0.01D, 1D / particleMaxAge);
    }

    @Override
    public void onUpdate() {
        if (particleAge > particleMaxAge) {
            setExpired();
            return;
        }
        particleAge++;

        prevPosX = posX;
        prevPosY = posY;
        prevPosZ = posZ;
        posX += motionX;
        posY += motionY;
        posZ += motionZ;
        motionX *= motionModifier;
        motionY *= motionModifier;
        motionZ *= motionModifier;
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
        final float a = 1F - (particleAge + partialTicks) / particleMaxAge;
        if (a <= 0F) return;
        GlStateManager.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        GlStateManager.color(particleRed, particleGreen, particleBlue, a);
        final float prevLightmapX = OpenGlHelper.lastBrightnessX;
        final float prevLightmapY = OpenGlHelper.lastBrightnessY;
        RenderingHelper.INSTANCE.setLightmapCoords(0F, 240F * a);
        Minecraft.getMinecraft().renderEngine.bindTexture(GLIMMER_TEXTURE);

        GlStateManager.pushMatrix();
        GlStateManager.translate(
                prevPosX + partialTicks * (posX - prevPosX) - interpPosX,
                prevPosY + partialTicks * (posY - prevPosY) - interpPosY,
                prevPosZ + partialTicks * (posZ - prevPosZ) - interpPosZ);
        RenderingHelper.INSTANCE.rotateBillboard();
        GuiRenderHelper.INSTANCE.drawTexturedQuad(-RADIUS, -RADIUS, RADIUS, RADIUS, 0D, 0D, 1D, 1D);
        GlStateManager.popMatrix();

        RenderingHelper.INSTANCE.setLightmapCoords(prevLightmapX, prevLightmapY);
        GlStateManager.color(1F, 1F, 1F, 1F);
    }

}
