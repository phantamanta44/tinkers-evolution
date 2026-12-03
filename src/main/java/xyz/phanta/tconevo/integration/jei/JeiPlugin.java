package xyz.phanta.tconevo.integration.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.runtime.SubtypeRegistry;
import net.minecraft.item.Item;
import slimeknights.tconstruct.plugin.jei.interpreter.ToolSubtypeInterpreter;
import xyz.phanta.tconevo.TconEvoMod;

import java.lang.reflect.Field;
import java.util.Map;

@JEIPlugin
public class JeiPlugin implements IModPlugin {

    private static final Field fSubtypeRegistry_interpreters;

    static {
        try {
            fSubtypeRegistry_interpreters = SubtypeRegistry.class.getDeclaredField("interpreters");
            fSubtypeRegistry_interpreters.setAccessible(true);
        } catch (final Exception e) {
            throw new IllegalStateException("Failed to initialize JEI reflection hacks!", e);
        }
    }

    @SuppressWarnings("unchecked")
    @Override
    public void registerItemSubtypes(ISubtypeRegistry registry) {
        if (registry instanceof SubtypeRegistry) {
            final Map<Item, ISubtypeRegistry.ISubtypeInterpreter> interpreters;
            try {
                interpreters = (Map<Item, ISubtypeRegistry.ISubtypeInterpreter>) fSubtypeRegistry_interpreters.get(registry);
            } catch (final Exception e) {
                throw new IllegalStateException("Failed to reflect JEI subtype interpreter table!", e);
            }
            interpreters.replaceAll((i, s) ->
                    s instanceof ToolSubtypeInterpreter ? ModSensitiveToolSubtypeInterepreter.INSTANCE : s);
        } else {
            TconEvoMod.LOGGER.error("JEI subtype registry is not the default JEI implementation: {}",
                    registry.getClass().getCanonicalName());
        }
    }

}
