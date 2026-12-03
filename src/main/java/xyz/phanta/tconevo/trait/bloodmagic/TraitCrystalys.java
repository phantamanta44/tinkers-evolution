package xyz.phanta.tconevo.trait.bloodmagic;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTrait;
import st.evening.mc.prelude.api.util.game.InvHelper;
import xyz.phanta.tconevo.TconEvoConfig;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.integration.bloodmagic.BloodMagicHooks;
import xyz.phanta.tconevo.util.ToolUtils;

import java.util.Optional;

public class TraitCrystalys extends AbstractTrait {

    public TraitCrystalys() {
        super(NameConst.TRAIT_CRYSTALYS, 0xe47f76);
    }

    @Override
    public void afterHit(ItemStack tool, EntityLivingBase player, EntityLivingBase target,
                         float damageDealt, boolean wasCritical, boolean wasHit) {
        if (target.world.isRemote || !wasHit || target.isEntityAlive() || target instanceof EntityAnimal) {
            return;
        }
        Optional<ItemStack> weakBloodShard = BloodMagicHooks.INSTANCE.getItemWeakBloodShard();
        if (weakBloodShard.isPresent()
                && ToolUtils.bernoulli(random, TconEvoConfig.moduleBloodMagic.crystalysDropProbability)) {
            InvHelper.INSTANCE.dropItem(weakBloodShard.get(), target.world, target.getPositionVector());
        }
    }

}
