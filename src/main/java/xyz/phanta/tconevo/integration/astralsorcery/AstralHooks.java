package xyz.phanta.tconevo.integration.astralsorcery;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import xyz.phanta.tconevo.integration.IntegrationHooks;
import xyz.phanta.tconevo.integration.naturalpledge.NaturalPledgeHooks;

public abstract class AstralHooks implements IntegrationHooks {

    public static final String MOD_ID = "astralsorcery";

    @Inject(value = MOD_ID, sided = true)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static AstralHooks INSTANCE = new Noop();

    public abstract boolean isConstellationInSky(World world, AstralConstellation constellation);

    @Nullable
    public abstract AstralConstellation resolveConstellation(Object constellation);

    public abstract void freezeTime(World world, BlockPos pos, Entity attacker, float range, int duration, boolean reducedParticles);

    public abstract void spawnFlare(EntityPlayer owner, EntityLivingBase aggro);

    public void drawMineralisArmourEffect(EntityPlayer player) {
        // clientside
    }

    public static class Noop extends AstralHooks {

        @Override
        public boolean isConstellationInSky(World world, AstralConstellation constellation) {
            return world.provider.isSurfaceWorld() && !world.isDaytime();
        }

        @Nullable
        @Override
        public AstralConstellation resolveConstellation(Object constellation) {
            return null;
        }

        @Override
        public void freezeTime(World world, BlockPos pos, Entity attacker, float range, int duration, boolean reducedParticles) {
            for (Entity entity : world.getEntitiesInAABBexcluding(attacker, new AxisAlignedBB(pos).grow(range), null)) {
                if (entity instanceof EntityLivingBase) {
                    NaturalPledgeHooks.INSTANCE.applyRooted((EntityLivingBase) entity, duration);
                }
            }
        }

        @Override
        public void spawnFlare(EntityPlayer owner, EntityLivingBase aggro) {
            // NO-OP
        }

    }

}
