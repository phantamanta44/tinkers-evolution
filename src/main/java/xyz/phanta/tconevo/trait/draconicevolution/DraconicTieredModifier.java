package xyz.phanta.tconevo.trait.draconicevolution;

import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;

import java.util.function.Consumer;

public interface DraconicTieredModifier {
    String LOC_CONFIG = "modifier.%s.config";

    default void getDraconicConfig(final int tier, final Consumer<IItemConfigField> registry) {}
}
