package xyz.phanta.tconevo.integration.naturalpledge;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import xyz.phanta.tconevo.integration.IntegrationHooks;

public abstract class NaturalPledgeHooks {

    public static final String MOD_ID = "naturalpledge";

    @IntegrationHooks.Inject(MOD_ID)
    @SuppressWarnings("StaticInitializerReferencesSubClass")
    public static NaturalPledgeHooks INSTANCE = new Noop();

    public abstract void applyRooted(EntityLivingBase entity, int duration);

    public static class Noop extends NaturalPledgeHooks {

        @Override
        public void applyRooted(EntityLivingBase entity, int duration) {
            if (entity instanceof EntityPlayer) {
                EntityPlayer player = (EntityPlayer)entity;
                if (player.capabilities.isFlying) {
                    player.capabilities.isFlying = false;
                    player.sendPlayerAbilities();
                }
            }
            entity.addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, duration, 127));
            entity.addPotionEffect(new PotionEffect(MobEffects.JUMP_BOOST, duration, 128));
        }

    }

}
