package xyz.phanta.tconevo.entity;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.tconstruct.library.entity.EntityProjectileBase;
import slimeknights.tconstruct.library.events.ProjectileEvent;
import xyz.phanta.tconevo.TconEvoMod;
import xyz.phanta.tconevo.client.fx.ParticleGlimmer;
import xyz.phanta.tconevo.init.TconEvoSounds;
import xyz.phanta.tconevo.network.SPacketMagicMissileExplosion;

import java.util.Random;

public class EntityMagicMissile extends EntityProjectileBase {

    private static final Random fxRand = new Random();

    public static final DataParameter<Integer> COLOUR = EntityDataManager.createKey(EntityMagicMissile.class, DataSerializers.VARINT);

    private final float renderSpinOffset = fxRand.nextFloat() * 360F;

    public EntityMagicMissile(World world, EntityLivingBase shooter, Vec3d dir, float velocity, ItemStack weapon) {
        super(world, shooter.posX, shooter.posY + shooter.getEyeHeight(), shooter.posZ);
        this.shootingEntity = shooter;
        this.bounceOnNoDamage = false;
        this.isImmuneToFire = true;
        // set a lower bound for velocity so the proj doesn't just float there indefinitely
        shoot(dir.x, dir.y, dir.z, Math.max(velocity, 0.05F), 0F);
        tinkerProjectile.setItemStack(weapon);
        tinkerProjectile.setLaunchingStack(weapon);
        tinkerProjectile.setPower(1F);
    }

    public EntityMagicMissile(World world) {
        super(world);
    }

    @Override
    protected void init() {
        setSize(0.5F, 0.5F);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        dataManager.register(COLOUR, 0);
    }

    public int getColour() {
        return dataManager.get(COLOUR);
    }

    public void setColour(int colour) {
        dataManager.set(COLOUR, colour);
    }

    public float getRenderSpinOffset() {
        return renderSpinOffset;
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (ticksExisted > 32) { // die if nothing is hit within a certain time
            onHitSomething();
        }
    }

    @Override
    public void updateInAir() {
        super.updateInAir();
        if (world.isRemote) {
            playFlightEffect();
        }
    }

    @Override
    public double getGravity() {
        return 0D;
    }

    @Override
    public boolean isInWater() {
        return false;
    }

    @Override
    public void onHitBlock(RayTraceResult trace) {
        inGround = true; // tells endspeed to stop simulating
        BlockPos hitBlockPos = trace.getBlockPos();
        IBlockState hitState = world.getBlockState(hitBlockPos);
        ProjectileEvent.OnHitBlock.fireEvent(this, getSpeed(), hitBlockPos, hitState);
        if (hitState.getMaterial() != Material.AIR) {
            hitState.getBlock().onEntityCollision(world, hitBlockPos, hitState, this);
        }
        onHitSomething();
    }

    @Override
    public boolean dealDamage(final float speed, final ItemStack item, final EntityLivingBase attacker,
                              final Entity target) {
        if (target == shootingEntity && ticksExisted < 5) return false;
        return super.dealDamage(speed, item, attacker, target);
    }

    @Override
    protected void onEntityHit(Entity entityHit) {
        if (entityHit == shootingEntity && ticksExisted < 5) return;
        onHitSomething();
    }

    protected void onHitSomething() {
        if (!world.isRemote) {
            final int colour = getColour();
            TconEvoMod.INSTANCE.getNetworkHandler().sendToAllTracking(
                    new SPacketMagicMissileExplosion(
                            posX, posY, posZ,
                            (byte) ((colour >> 16) & 0xFF), (byte) ((colour >> 8) & 0xFF), (byte) (colour & 0xFF),
                            shootingEntity != null ? shootingEntity.getSoundCategory() : SoundCategory.NEUTRAL),
                    this);
        }
        setDead();
    }

    @SideOnly(Side.CLIENT)
    private void playFlightEffect() {
        if (fxRand.nextBoolean()) return;
        final int colour = getColour();
        final double x = posX + fxRand.nextGaussian() * 0.1D;
        final double y = posY + 0.25D + fxRand.nextGaussian() * 0.1D;
        final double z = posZ + fxRand.nextGaussian() * 0.1D;
        Minecraft.getMinecraft().effectRenderer.addEffect(new ParticleGlimmer(
                world, x, y, z,
                fxRand.nextGaussian() * 0.02D, fxRand.nextGaussian() * 0.02D, fxRand.nextGaussian() * 0.02D,
                ((colour >> 16) & 0xFF) / 255F, ((colour >> 8) & 0xFF) / 255F, (colour & 0xFF) / 255F, 8));
    }

    @SideOnly(Side.CLIENT)
    public static void playHitEffect(final World world,
                                     final double x, final double y, final double z,
                                     final float r, final float g, final float b,
                                     final SoundCategory soundCategory) {
        world.playSound(x, y, z, TconEvoSounds.TOOL_SCEPTRE_HIT_MISSILE, soundCategory,
                0.75F, 1F + fxRand.nextFloat() * 0.333F, false);
        final ParticleManager fx = Minecraft.getMinecraft().effectRenderer;
        for (int i = 0; i < 8; i++) {
            final double px = x + fxRand.nextGaussian() * 0.2D;
            final double py = y + fxRand.nextGaussian() * 0.2D;
            final double pz = z + fxRand.nextGaussian() * 0.2D;
            fx.addEffect(new ParticleGlimmer(
                    world, px, py, pz, (px - x) * 0.4D, (py - y) * 0.4D, (pz - z) * 0.4D, r, g, b, 12));
        }
    }

    @Override
    protected void playHitEntitySound() {
        // NO-OP
    }

}
