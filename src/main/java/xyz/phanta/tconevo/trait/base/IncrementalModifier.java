package xyz.phanta.tconevo.trait.base;

import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.IModifier;

public interface IncrementalModifier extends IModifier {

    String getBaseIdentifier();

    int getLevelIncrement();

    int getLevelMaximum();

    default LevelCombiner getLevelCombiner() {
        return LevelCombiner.MAX;
    }

    default void applyEffectIncremental(NBTTagCompound rootTag, int prevLevel, int newLevel) {
        // NO-OP
    }

    enum LevelCombiner {

        SUM {
            @Override
            public int apply(final int a, final int b) {
                return a + b;
            }
        },
        MAX {
            @Override
            public int apply(final int a, final int b) {
                return Math.max(a, b);
            }
        };

        public abstract int apply(int a, int b);

    }

}
