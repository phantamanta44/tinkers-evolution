package xyz.phanta.tconevo.init;

import io.github.phantamanta44.libnine.InitMe;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import xyz.phanta.tconevo.TconEvoConsts;
import xyz.phanta.tconevo.TconEvoMod;

public class TconEvoSounds {

    private TconEvoSounds() {
        // NO-OP
    }

    public static final SoundEvent ENTITY_EVASION_DODGE = newSound("entity.evasion_dodge");

    public static final SoundEvent ITEM_MEAT_INGOT_EAT = newSound("item.meat_ingot.eat");

    public static final SoundEvent TOOL_SCEPTRE_FIRE = newSound("tool.sceptre.fire");
    public static final SoundEvent TOOL_SCEPTRE_HIT_MISSILE = newSound("tool.sceptre.hit_missile");

    public static final SoundEvent FX_PURGE = newSound("fx.purge");
    public static final SoundEvent FX_OMNIPOTENT = newSound("fx.omnipotent");
    public static final SoundEvent FX_CHAIN_LIGHTNING = newSound("fx.chain_lightning");
    public static final SoundEvent FX_STAGGER = newSound("fx.stagger");

    private static SoundEvent newSound(final String path) {
        final ResourceLocation name = TconEvoMod.INSTANCE.newResourceLocation(path);
        return new SoundEvent(name).setRegistryName(name);
    }

    @InitMe(TconEvoConsts.MOD_ID)
    public static void init() {
        MinecraftForge.EVENT_BUS.register(new TconEvoSounds());
    }

    @SubscribeEvent
    public void onRegisterSounds(final RegistryEvent.Register<SoundEvent> event) {
        final IForgeRegistry<SoundEvent> reg = event.getRegistry();
        reg.register(ENTITY_EVASION_DODGE);
        reg.register(ITEM_MEAT_INGOT_EAT);
        reg.register(TOOL_SCEPTRE_FIRE);
        reg.register(TOOL_SCEPTRE_HIT_MISSILE);
        reg.register(FX_PURGE);
        reg.register(FX_OMNIPOTENT);
        reg.register(FX_CHAIN_LIGHTNING);
        reg.register(FX_STAGGER);
    }

}
