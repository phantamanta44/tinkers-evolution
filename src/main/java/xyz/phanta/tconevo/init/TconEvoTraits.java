package xyz.phanta.tconevo.init;

import com.google.common.collect.Sets;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.Modifier;
import slimeknights.tconstruct.library.traits.AbstractTrait;
import xyz.phanta.tconevo.TconEvoConfig;
import xyz.phanta.tconevo.integration.actuallyadditions.ActuallyHooks;
import xyz.phanta.tconevo.integration.advsolars.AdvSolarHooks;
import xyz.phanta.tconevo.integration.astralsorcery.AstralConstellation;
import xyz.phanta.tconevo.integration.draconicevolution.DraconicHooks;
import xyz.phanta.tconevo.integration.elenaidodge.ElenaiDodgeHooks;
import xyz.phanta.tconevo.integration.enderio.EnderIoHooks;
import xyz.phanta.tconevo.integration.envtech.EnvTechHooks;
import xyz.phanta.tconevo.integration.ic2.Ic2Hooks;
import xyz.phanta.tconevo.integration.mekanism.MekanismGensHooks;
import xyz.phanta.tconevo.integration.mekanism.MekanismHooks;
import xyz.phanta.tconevo.integration.redstonerepository.RedstoneRepositoryHooks;
import xyz.phanta.tconevo.integration.solarflux.SolarFluxHooks;
import xyz.phanta.tconevo.integration.techreborn.TechRebornHooks;
import xyz.phanta.tconevo.integration.thermal.ThermalHooks;
import xyz.phanta.tconevo.item.ItemMaterial;
import xyz.phanta.tconevo.trait.ModifierAccuracy;
import xyz.phanta.tconevo.trait.ModifierArtifact;
import xyz.phanta.tconevo.trait.ModifierFluxed;
import xyz.phanta.tconevo.trait.ModifierPhotovoltaic;
import xyz.phanta.tconevo.trait.TraitAftershock;
import xyz.phanta.tconevo.trait.TraitBattleFuror;
import xyz.phanta.tconevo.trait.TraitBlasting;
import xyz.phanta.tconevo.trait.TraitCascading;
import xyz.phanta.tconevo.trait.TraitChainLightning;
import xyz.phanta.tconevo.trait.TraitCorrupting;
import xyz.phanta.tconevo.trait.TraitCrystalline;
import xyz.phanta.tconevo.trait.TraitCulling;
import xyz.phanta.tconevo.trait.TraitDeadlyPrecision;
import xyz.phanta.tconevo.trait.TraitEnergized;
import xyz.phanta.tconevo.trait.TraitExecutor;
import xyz.phanta.tconevo.trait.TraitFertilizing;
import xyz.phanta.tconevo.trait.TraitFootFleet;
import xyz.phanta.tconevo.trait.TraitImpactForce;
import xyz.phanta.tconevo.trait.TraitJuggernaut;
import xyz.phanta.tconevo.trait.TraitLuminiferous;
import xyz.phanta.tconevo.trait.TraitModifiable;
import xyz.phanta.tconevo.trait.TraitMortalWounds;
import xyz.phanta.tconevo.trait.TraitOpportunist;
import xyz.phanta.tconevo.trait.TraitOverwhelm;
import xyz.phanta.tconevo.trait.TraitPhotosynthetic;
import xyz.phanta.tconevo.trait.TraitPiezoelectric;
import xyz.phanta.tconevo.trait.TraitPurging;
import xyz.phanta.tconevo.trait.TraitRejuvenating;
import xyz.phanta.tconevo.trait.TraitRelentless;
import xyz.phanta.tconevo.trait.TraitRuination;
import xyz.phanta.tconevo.trait.TraitStaggering;
import xyz.phanta.tconevo.trait.TraitSundering;
import xyz.phanta.tconevo.trait.TraitThundergodWrath;
import xyz.phanta.tconevo.trait.TraitTrueStrike;
import xyz.phanta.tconevo.trait.TraitVampiric;
import xyz.phanta.tconevo.trait.astralsorcery.ModifierAttuned;
import xyz.phanta.tconevo.trait.astralsorcery.TraitAstral;
import xyz.phanta.tconevo.trait.avaritia.TraitCondensing;
import xyz.phanta.tconevo.trait.avaritia.TraitInfinitum;
import xyz.phanta.tconevo.trait.avaritia.TraitOmnipotence;
import xyz.phanta.tconevo.trait.bloodmagic.TraitBloodbound;
import xyz.phanta.tconevo.trait.bloodmagic.TraitCrystalys;
import xyz.phanta.tconevo.trait.bloodmagic.TraitSentient;
import xyz.phanta.tconevo.trait.bloodmagic.TraitWillful;
import xyz.phanta.tconevo.trait.botania.TraitAuraSiphon;
import xyz.phanta.tconevo.trait.botania.TraitFaeVoice;
import xyz.phanta.tconevo.trait.botania.TraitGaiaWrath;
import xyz.phanta.tconevo.trait.botania.TraitManaInfused;
import xyz.phanta.tconevo.trait.draconicevolution.ModifierDraconic;
import xyz.phanta.tconevo.trait.draconicevolution.ModifierDraconicArrowDamage;
import xyz.phanta.tconevo.trait.draconicevolution.ModifierDraconicArrowSpeed;
import xyz.phanta.tconevo.trait.draconicevolution.ModifierDraconicAttackAoe;
import xyz.phanta.tconevo.trait.draconicevolution.ModifierDraconicAttackDamage;
import xyz.phanta.tconevo.trait.draconicevolution.ModifierDraconicDigAoe;
import xyz.phanta.tconevo.trait.draconicevolution.ModifierDraconicDigSpeed;
import xyz.phanta.tconevo.trait.draconicevolution.ModifierDraconicDrawSpeed;
import xyz.phanta.tconevo.trait.draconicevolution.ModifierDraconicEnergy;
import xyz.phanta.tconevo.trait.draconicevolution.ModifierEntropic;
import xyz.phanta.tconevo.trait.draconicevolution.ModifierFluxBurn;
import xyz.phanta.tconevo.trait.draconicevolution.ModifierPrimordial;
import xyz.phanta.tconevo.trait.draconicevolution.ModifierReaping;
import xyz.phanta.tconevo.trait.draconicevolution.TraitEvolved;
import xyz.phanta.tconevo.trait.draconicevolution.TraitSoulRend;
import xyz.phanta.tconevo.trait.elenaidodge.ModifierGrounding;
import xyz.phanta.tconevo.trait.ic2.TraitElectric;
import xyz.phanta.tconevo.trait.industrialforegoing.TraitSlimeyPink;
import xyz.phanta.tconevo.trait.projecte.TraitEternalDensity;
import xyz.phanta.tconevo.trait.thaumcraft.TraitWarping;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

public class TconEvoTraits {

    private static final Set<String> blacklisted = Sets.newHashSet(TconEvoConfig.disabledModifiers);

    public static boolean isModifierEnabled(Modifier mod) {
        return !blacklisted.contains(
                mod instanceof AbstractTrait ? ((AbstractTrait)mod).getModifierIdentifier() : mod.identifier);
    }

    public static final TraitAftershock[] TRAIT_AFTERSHOCK = {
            new TraitAftershock(1), new TraitAftershock(2), new TraitAftershock(3)
    };
    public static final TraitBattleFuror TRAIT_BATTLE_FUROR = new TraitBattleFuror();
    public static final TraitBlasting TRAIT_BLASTING = new TraitBlasting();
    public static final TraitCascading TRAIT_CASCADING = new TraitCascading();
    public static final TraitChainLightning TRAIT_CHAIN_LIGHTNING = new TraitChainLightning();
    public static final TraitCorrupting TRAIT_CORRUPTING = new TraitCorrupting();
    public static final TraitCrystalline TRAIT_CRYSTALLINE = new TraitCrystalline();
    public static final TraitCulling TRAIT_CULLING = new TraitCulling();
    public static final TraitDeadlyPrecision TRAIT_DEADLY_PRECISION = new TraitDeadlyPrecision();
    public static final TraitEnergized[] TRAIT_ENERGIZED = {
            new TraitEnergized(1), new TraitEnergized(2)
    };
    public static final TraitExecutor TRAIT_EXECUTOR = new TraitExecutor();
    public static final TraitFertilizing TRAIT_FERTILIZING = new TraitFertilizing();
    public static final TraitFootFleet TRAIT_FOOT_FLEET = new TraitFootFleet();
    public static final TraitImpactForce TRAIT_IMPACT_FORCE = new TraitImpactForce();
    public static final TraitJuggernaut TRAIT_JUGGERNAUT = new TraitJuggernaut();
    public static final TraitLuminiferous TRAIT_LUMINIFEROUS = new TraitLuminiferous();
    public static final TraitModifiable[] TRAIT_MODIFIABLE = {
            new TraitModifiable(1), new TraitModifiable(2), new TraitModifiable(3)
    };
    public static final TraitMortalWounds TRAIT_MORTAL_WOUNDS = new TraitMortalWounds();
    public static final TraitOpportunist TRAIT_OPPORTUNIST = new TraitOpportunist();
    public static final TraitOverwhelm TRAIT_OVERWHELM = new TraitOverwhelm();
    public static final TraitPhotosynthetic TRAIT_PHOTOSYNTHETIC = new TraitPhotosynthetic();
    public static final TraitPiezoelectric TRAIT_PIEZOELECTRIC = new TraitPiezoelectric();
    public static final TraitPurging[] TRAIT_PURGING = {
            new TraitPurging(1), new TraitPurging(2), new TraitPurging(3)
    };
    public static final TraitRejuvenating TRAIT_REJUVENATING = new TraitRejuvenating();
    public static final TraitRelentless TRAIT_RELENTLESS = new TraitRelentless();
    public static final TraitRuination TRAIT_RUINATION = new TraitRuination();
    public static final TraitSundering TRAIT_SUNDERING = new TraitSundering();
    public static final TraitStaggering TRAIT_STAGGERING = new TraitStaggering();
    public static final TraitThundergodWrath TRAIT_THUNDERGOD_WRATH = new TraitThundergodWrath();
    public static final TraitTrueStrike TRAIT_TRUE_STRIKE = new TraitTrueStrike();
    public static final TraitVampiric TRAIT_VAMPIRIC = new TraitVampiric();

    public static final ModifierArtifact MOD_ARTIFACT = new ModifierArtifact();
    public static final ModifierFluxed MOD_FLUXED = new ModifierFluxed();
    public static final ModifierPhotovoltaic MOD_PHOTOVOLTAIC = new ModifierPhotovoltaic();
    public static final ModifierAccuracy MOD_ACCURACY = new ModifierAccuracy();

    // astral sorcery
    public static final TraitAstral TRAIT_ASTRAL = new TraitAstral();
    public static final Map<AstralConstellation, ModifierAttuned> MOD_ATTUNED = new EnumMap<>(AstralConstellation.class);

    static {
        for (ModifierAttuned mod : Arrays.asList(
                new ModifierAttuned.Aevitas(), new ModifierAttuned.Armara(), new ModifierAttuned.Discidia(),
                new ModifierAttuned.Evorsio(), new ModifierAttuned.Vicio(), new ModifierAttuned.Bootes(),
                new ModifierAttuned.Fornax(), new ModifierAttuned.Horologium(), new ModifierAttuned.Lucerna(),
                new ModifierAttuned.Mineralis(), new ModifierAttuned.Octans(), new ModifierAttuned.Pelotrio())) {
            MOD_ATTUNED.put(mod.getConstellation(), mod);
        }
    }

    // avaritia
    public static final TraitCondensing TRAIT_CONDENSING = new TraitCondensing();
    public static final TraitInfinitum TRAIT_INFINITUM = new TraitInfinitum();
    public static final TraitOmnipotence TRAIT_OMNIPOTENCE = new TraitOmnipotence();

    // blood magic
    public static final TraitCrystalys TRAIT_CRYSTALYS = new TraitCrystalys();
    public static final TraitBloodbound TRAIT_BLOODBOUND = new TraitBloodbound();
    public static final TraitSentient TRAIT_SENTIENT = new TraitSentient();
    public static final TraitWillful TRAIT_WILLFUL = new TraitWillful();

    // botania
    public static final TraitManaInfused TRAIT_MANA_INFUSED = new TraitManaInfused();
    public static final TraitAuraSiphon TRAIT_AURA_SIPHON = new TraitAuraSiphon();
    public static final TraitFaeVoice TRAIT_FAE_VOICE = new TraitFaeVoice();
    public static final TraitGaiaWrath TRAIT_GAIA_WRATH = new TraitGaiaWrath();

    // draconic evolution
    public static final TraitSoulRend[] TRAIT_SOUL_REND = {
            new TraitSoulRend(1), new TraitSoulRend(2), new TraitSoulRend(3)
    };
    public static final TraitEvolved[] TRAIT_EVOLVED = {
            new TraitEvolved(1), new TraitEvolved(2), new TraitEvolved(3)
    };
    public static final ModifierDraconic MOD_DRACONIC_ENERGY = new ModifierDraconicEnergy();
    public static final ModifierDraconic MOD_DRACONIC_DIG_SPEED = new ModifierDraconicDigSpeed();
    public static final ModifierDraconic MOD_DRACONIC_DIG_AOE = new ModifierDraconicDigAoe();
    public static final ModifierDraconic MOD_DRACONIC_ATTACK_DAMAGE = new ModifierDraconicAttackDamage();
    public static final ModifierDraconic MOD_DRACONIC_ATTACK_AOE = new ModifierDraconicAttackAoe();
    public static final ModifierDraconic MOD_DRACONIC_ARROW_DAMAGE = new ModifierDraconicArrowDamage();
    public static final ModifierDraconic MOD_DRACONIC_DRAW_SPEED = new ModifierDraconicDrawSpeed();
    public static final ModifierDraconic MOD_DRACONIC_ARROW_SPEED = new ModifierDraconicArrowSpeed();
    public static final ModifierReaping MOD_REAPING = new ModifierReaping();
    public static final ModifierEntropic MOD_ENTROPIC = new ModifierEntropic();
    public static final ModifierFluxBurn MOD_FLUX_BURN = new ModifierFluxBurn();
    public static final ModifierPrimordial MOD_PRIMORDIAL = new ModifierPrimordial();

    // elenai dodge
    public static final ModifierGrounding MOD_GROUNDING = new ModifierGrounding();

    // industrial foregoing
    public static final TraitSlimeyPink TRAIT_SLIMEY_PINK = new TraitSlimeyPink();

    // industrialcraft 2
    public static final TraitElectric TRAIT_ELECTRIC = new TraitElectric();

    // project: e
    public static final TraitEternalDensity[] TRAIT_ETERNAL_DENSITY = {
            new TraitEternalDensity(1), new TraitEternalDensity(2)
    };

    // thaumcraft
    public static final TraitWarping TRAIT_WARPING = new TraitWarping();

    public static final List<Modifier> MODIFIERS = Arrays.asList(
            MOD_FLUXED, MOD_PHOTOVOLTAIC, MOD_ACCURACY,
            MOD_REAPING, MOD_ENTROPIC, MOD_FLUX_BURN, MOD_PRIMORDIAL,
            MOD_GROUNDING);

    public static void initModifierMaterials() {
        addModItem(MOD_ARTIFACT, ItemMaterial.Type.ARTIFACT_UNSEALER.newStack(1));
        addModItem(MOD_ACCURACY, ItemMaterial.Type.WIDE_LENS.newStack(1));

        // actually additions
        addModItemOpt(MOD_FLUXED, ActuallyHooks.INSTANCE::getItemBatterySingle);
        addModItemOpt(MOD_FLUXED, ActuallyHooks.INSTANCE::getItemBatteryDouble);
        addModItemOpt(MOD_FLUXED, ActuallyHooks.INSTANCE::getItemBatteryTriple);
        addModItemOpt(MOD_FLUXED, ActuallyHooks.INSTANCE::getItemBatteryQuadra);
        addModItemOpt(MOD_FLUXED, ActuallyHooks.INSTANCE::getItemBatteryPenta);
        addModItemOpt(MOD_PHOTOVOLTAIC, ActuallyHooks.INSTANCE::getItemSolarPanel);

        // advanced solar panels
        addModItemOpt(MOD_PHOTOVOLTAIC, AdvSolarHooks.INSTANCE::getItemAdvancedSolar);
        addModItemOpt(MOD_PHOTOVOLTAIC, AdvSolarHooks.INSTANCE::getItemHybridSolar);
        addModItemOpt(MOD_PHOTOVOLTAIC, AdvSolarHooks.INSTANCE::getItemUltimateSolar);
        addModItemOpt(MOD_PHOTOVOLTAIC, AdvSolarHooks.INSTANCE::getItemQuantumSolar);

        // draconic evolution
        addModItemOpt(MOD_REAPING, DraconicHooks.INSTANCE::getItemEnderEnergyManipulator);
        addModItemOpt(MOD_ENTROPIC, DraconicHooks.INSTANCE::getItemDraconicEnergyCore);
        addModItemOpt(MOD_FLUX_BURN, DraconicHooks.INSTANCE::getItemWyvernEnergyCore);
        addModItemOpt(MOD_PRIMORDIAL, DraconicHooks.INSTANCE::getItemChaosShard);
        addModItemOpt(MOD_FLUXED, DraconicHooks.INSTANCE::getItemWyvernCapacitor);
        addModItemOpt(MOD_FLUXED, DraconicHooks.INSTANCE::getItemDraconicCapacitor);

        // elenai dodge
        addModItemOpt(MOD_GROUNDING, ElenaiDodgeHooks.INSTANCE::getItemFeatheryGold);

        // ender io
        addModItemOpt(MOD_FLUXED, EnderIoHooks.INSTANCE::getItemInvChargerSimple);
        addModItemOpt(MOD_FLUXED, EnderIoHooks.INSTANCE::getItemInvChargerBasic);
        addModItemOpt(MOD_FLUXED, EnderIoHooks.INSTANCE::getItemInvChargerNormal);
        addModItemOpt(MOD_FLUXED, EnderIoHooks.INSTANCE::getItemInvChargerVibrant);
        for (ItemStack stack : EnderIoHooks.INSTANCE.getSolarItems()) {
            addModItem(MOD_PHOTOVOLTAIC, stack);
        }

        // environmental tech
        addModItemOpt(MOD_PHOTOVOLTAIC, EnvTechHooks.INSTANCE::getItemSolarLitherite);
        addModItemOpt(MOD_PHOTOVOLTAIC, EnvTechHooks.INSTANCE::getItemSolarErodium);
        addModItemOpt(MOD_PHOTOVOLTAIC, EnvTechHooks.INSTANCE::getItemSolarKyronite);
        addModItemOpt(MOD_PHOTOVOLTAIC, EnvTechHooks.INSTANCE::getItemSolarPladium);
        addModItemOpt(MOD_PHOTOVOLTAIC, EnvTechHooks.INSTANCE::getItemSolarIonite);
        addModItemOpt(MOD_PHOTOVOLTAIC, EnvTechHooks.INSTANCE::getItemSolarAethium);

        // industrialcraft 2
        addModItemOpt(MOD_PHOTOVOLTAIC, Ic2Hooks.INSTANCE::getItemSolarPanel);

        // mekanism
        addModItemOpt(MOD_FLUXED, MekanismHooks.INSTANCE::getItemEnergyTablet);
        addModItemOpt(MOD_PHOTOVOLTAIC, MekanismGensHooks.INSTANCE::getItemSolarGen);
        addModItemOpt(MOD_PHOTOVOLTAIC, MekanismGensHooks.INSTANCE::getItemSolarGenAdv);

        // redstone arsenal/repository
        addModItemOpt(MOD_FLUXED, RedstoneRepositoryHooks.INSTANCE::getItemGelidCapacitor);

        // solar flux reborn
        SolarFluxHooks.INSTANCE.getSolarTypes().forEach(s -> addModItem(MOD_PHOTOVOLTAIC, s.newStack(1)));

        // tech reborn
        TechRebornHooks.INSTANCE.getSolarPanels().forEach(e -> addModItem(MOD_PHOTOVOLTAIC, e.getFirst()));

        // thermal series
        for (int i = 0; i < 5; i++) { // basic, hardened, redstone, signalum, resonant
            final int tier = i; // closure bindings!
            addModItemOpt(MOD_FLUXED, () -> ThermalHooks.INSTANCE.getItemFluxCapacitor(tier));
        }
    }

    private static void addModItemOpt(Modifier mod, Supplier<Optional<ItemStack>> materialGetter) {
        if (isModifierEnabled(mod)) {
            materialGetter.get().ifPresent(s -> mod.addItem(s, 1, 1));
        }
    }

    private static void addModItem(Modifier mod, ItemStack material) {
        if (isModifierEnabled(mod)) {
            mod.addItem(material, 1, 1);
        }
    }

}
