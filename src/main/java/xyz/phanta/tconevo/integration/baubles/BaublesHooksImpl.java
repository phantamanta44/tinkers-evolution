package xyz.phanta.tconevo.integration.baubles;

import baubles.api.BaublesApi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.IItemHandler;
import org.jspecify.annotations.Nullable;

public class BaublesHooksImpl extends BaublesHooks {

    @Nullable
    @Override
    public IItemHandler getBaublesInventory(EntityPlayer player) {
        return BaublesApi.getBaublesHandler(player);
    }

}
