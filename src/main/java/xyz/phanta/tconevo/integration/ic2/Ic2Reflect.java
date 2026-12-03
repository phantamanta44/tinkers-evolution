package xyz.phanta.tconevo.integration.ic2;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Ic2Reflect {

    @Nullable
    private static final Field fTileEntitySolarGenerator_energyMultiplier;
    @Nullable
    private static final Method mTileEntitySolarGenerator_getSkyLight;

    static {
        try {
            Class<?> tTileEntitySolarGenerator = null;
            try { // this may fail for ic2 classic
                tTileEntitySolarGenerator = Class.forName("ic2.core.block.generator.tileentity.TileEntitySolarGenerator");
            } catch (ClassNotFoundException e) {
                // NO-OP
            }
            if (tTileEntitySolarGenerator != null) {
                fTileEntitySolarGenerator_energyMultiplier = tTileEntitySolarGenerator.getDeclaredField("energyMultiplier");
                fTileEntitySolarGenerator_energyMultiplier.setAccessible(true);
                mTileEntitySolarGenerator_getSkyLight = tTileEntitySolarGenerator.getDeclaredMethod("getSkyLight", World.class, BlockPos.class);
                mTileEntitySolarGenerator_getSkyLight.setAccessible(true);
            } else {
                fTileEntitySolarGenerator_energyMultiplier = null;
                mTileEntitySolarGenerator_getSkyLight = null;
            }
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to initialize IC2 reflection hacks!", e);
        }
    }

    public static boolean canGetSolarMultiplier() {
        return fTileEntitySolarGenerator_energyMultiplier != null;
    }

    public static double getSolarMultiplier() {
        if (fTileEntitySolarGenerator_energyMultiplier == null) return 0D;
        try {
            return fTileEntitySolarGenerator_energyMultiplier.getDouble(null);
        } catch (final Exception e) {
            return 0D;
        }
    }

    public static boolean canGetSkyLight() {
        return mTileEntitySolarGenerator_getSkyLight != null;
    }

    public static float getSkyLight(World world, BlockPos pos) {
        if (mTileEntitySolarGenerator_getSkyLight == null) return 0F;
        try {
            return (float) mTileEntitySolarGenerator_getSkyLight.invoke(null, world, pos);
        } catch (final Exception e) {
            return 0F;
        }
    }

}
