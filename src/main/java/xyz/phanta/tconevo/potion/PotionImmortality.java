package xyz.phanta.tconevo.potion;

import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.init.TconEvoPotions;

import java.util.Collections;
import java.util.List;

public class PotionImmortality extends Potion {

    public PotionImmortality() {
        super(false, 0xebc083);
        setPotionName(TconEvoPotions.PREFIX + NameConst.POTION_IMMORTALITY);
        setBeneficial();
    }

    @Override
    public List<ItemStack> getCurativeItems() {
        return Collections.emptyList();
    }

}
