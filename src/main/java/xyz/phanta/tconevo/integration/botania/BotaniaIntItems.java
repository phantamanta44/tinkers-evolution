package xyz.phanta.tconevo.integration.botania;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.registry.GameRegistry;
import xyz.phanta.tconevo.TconEvoConsts;
import xyz.phanta.tconevo.client.util.IntegrationLocal;
import xyz.phanta.tconevo.constant.NameConst;

@IntegrationLocal
@GameRegistry.ObjectHolder(TconEvoConsts.MOD_ID)
@Mod.EventBusSubscriber(modid = TconEvoConsts.MOD_ID)
public class BotaniaIntItems {

    public static final ItemManaGiver MANA_GIVER = new ItemManaGiver();

    static {
        MANA_GIVER.setRegistryName(new ResourceLocation(TconEvoConsts.MOD_ID, NameConst.ITEM_MANA_GIVER));
    }

}
