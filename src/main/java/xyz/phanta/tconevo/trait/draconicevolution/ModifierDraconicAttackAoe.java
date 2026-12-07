package xyz.phanta.tconevo.trait.draconicevolution;

import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import slimeknights.tconstruct.library.Util;
import slimeknights.tconstruct.library.events.TinkerToolEvent;
import slimeknights.tconstruct.library.tinkering.Category;
import slimeknights.tconstruct.library.tools.ToolCore;
import slimeknights.tconstruct.library.utils.ToolHelper;
import slimeknights.tconstruct.tools.tools.Scythe;
import st.evening.mc.prelude.api.util.math.MathsHelper;
import xyz.phanta.tconevo.TconEvoConsts;
import xyz.phanta.tconevo.TconEvoMod;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.integration.draconicevolution.DraconicHooks;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;

public class ModifierDraconicAttackAoe extends ModifierDraconic {

    private static final String CONFIG_KEY = TconEvoConsts.MOD_ID + ".bonusAttackAoe";

    private final Set<UUID> alreadyAttacked = new HashSet<>();

    public ModifierDraconicAttackAoe() {
        super(NameConst.MOD_DRACONIC_ATTACK_AOE, Category.WEAPON);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onAttackAoe(TinkerToolEvent.ExtraBlockBreak event) {
        if (TconEvoMod.PROXY.getPlayerStateHandler().isPlayerAttacking(event.player)) {
            int aoe = getDraconicTier(event.itemStack);
            if (aoe > 0) {
                aoe = getAttackAoe(event.itemStack, aoe);
                event.width += aoe;
                event.height += aoe;
                event.depth += aoe;
            }
            alreadyAttacked.add(event.player.getUniqueID());
        }
    }

    @SubscribeEvent
    public void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            alreadyAttacked.clear();
        }
    }

    // adapted from DE's ToolBase#onLeftClickEntity
    @Override
    public void afterHit(ItemStack tool, EntityLivingBase playerEntity, EntityLivingBase target,
                         float damageDealt, boolean wasCritical, boolean wasHit) {
        if (target.world.isRemote || !wasHit || !(playerEntity instanceof EntityPlayer) || !(tool.getItem() instanceof ToolCore)) {
            return;
        }
        ToolCore toolItem = (ToolCore) tool.getItem();
        if (toolItem instanceof Scythe) { // there should really be a more generic way to check for aoe weapons
            return;
        }
        EntityPlayer player = (EntityPlayer) playerEntity;
        if (alreadyAttacked.contains(player.getUniqueID()) || player.getCooledAttackStrength(0.5F) < 0.95F) {
            return;
        }
        int aoe = getDraconicTier(tool);
        if (aoe <= 0) {
            return;
        }
        alreadyAttacked.add(player.getUniqueID());
        aoe = getAttackAoe(tool, aoe);
        for (Entity hit : player.world.getEntitiesInAABBexcluding(target, target.getEntityBoundingBox().grow(aoe, 0.25D, aoe), null)) {
            if (hit instanceof EntityLivingBase && hit != player && !player.isOnSameTeam(hit)) {
                ((EntityLivingBase) hit).knockBack(player, 0.4F,
                        MathHelper.sin(player.rotationYaw * MathsHelper.D2R_F), -MathHelper.cos(player.rotationYaw * MathsHelper.D2R_F));
                ToolHelper.attackEntity(tool, toolItem, player, hit, null, false);
            }
        }
        double reachDist = player.getEntityAttribute(EntityPlayer.REACH_DISTANCE).getAttributeValue() + 1D;
        if (player.getDistanceSq(target) < reachDist * reachDist) {
            player.world.playSound(null, player.posX, player.posY, player.posZ, SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP,
                    player.getSoundCategory(), 1F, 1F);
            player.spawnSweepParticles();
        }
    }

    @Override
    public void getDraconicConfig(final int tier, final Consumer<IItemConfigField> registry) {
        final int maxValue = getMaxAttackAoe(tier);
        DraconicHooks.INSTANCE.addItemConfigInt(
                registry, CONFIG_KEY, maxValue, 0, maxValue, Util.translate(LOC_CONFIG, getIdentifier()));
    }

    private static int getMaxAttackAoe(int tier) {
        switch (tier) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 5;
            case 4:
                return 10;
            default:
                return 0;
        }
    }

    private static int getAttackAoe(final ItemStack stack, final int tier) {
        return MathHelper.clamp(DraconicHooks.INSTANCE.getItemConfigInt(stack, CONFIG_KEY), 0, getMaxAttackAoe(tier));
    }

}
