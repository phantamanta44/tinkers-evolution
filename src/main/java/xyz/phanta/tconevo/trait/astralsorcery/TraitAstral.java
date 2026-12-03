package xyz.phanta.tconevo.trait.astralsorcery;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import org.jspecify.annotations.Nullable;
import slimeknights.tconstruct.library.events.TinkerCraftingEvent;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.modifiers.TinkerGuiException;
import slimeknights.tconstruct.library.traits.AbstractTrait;
import slimeknights.tconstruct.library.utils.TagUtil;
import xyz.phanta.tconevo.TconEvoMod;
import xyz.phanta.tconevo.capability.AstralAttunable;
import xyz.phanta.tconevo.constant.NameConst;
import xyz.phanta.tconevo.init.TconEvoCaps;
import xyz.phanta.tconevo.init.TconEvoTraits;
import xyz.phanta.tconevo.integration.astralsorcery.AstralConstellation;
import xyz.phanta.tconevo.integration.gamestages.GameStagesHooks;
import xyz.phanta.tconevo.util.CommonFakePlayer;
import xyz.phanta.tconevo.util.ToolUtils;

public class TraitAstral extends AbstractTrait {

    public static final int COLOUR = 0xdddddd;

    public TraitAstral() {
        super(NameConst.TRAIT_ASTRAL, COLOUR);
        TconEvoMod.PROXY.getToolCapHandler().addModifierCap(this, AttunableToolHandler::new);
    }

    public static class AttunableToolHandler implements AstralAttunable, ICapabilityProvider {

        private final ItemStack stack;

        public AttunableToolHandler(ItemStack stack) {
            this.stack = stack;
        }

        @Override
        public boolean canAttune() {
            return ModifierAttuned.getAttunement(stack) == null;
        }

        @Override
        public void copyUnattunedProperties(ItemStack tuned) {
            tuned.setTagCompound(TagUtil.getTagSafe(stack).copy());
        }

        @Override
        public void attune(AstralConstellation constellation) {
            IModifier mod = getModifier(constellation);
            if (mod != null) {
                ItemStack result = stack.copy();
                try {
                    GameStagesHooks.INSTANCE.startBypass();
                    mod.apply(result);
                    TinkerCraftingEvent.ToolModifyEvent.fireEvent(result, CommonFakePlayer.getInstance(), stack.copy());
                    ToolUtils.rebuildToolStack(result);
                } catch (TinkerGuiException e) {
                    return;
                } finally {
                    GameStagesHooks.INSTANCE.endBypass();
                }
                stack.setTagCompound(TagUtil.getTagSafe(result));
            }
        }

        @Nullable
        protected IModifier getModifier(AstralConstellation constellation) {
            return TconEvoTraits.MOD_ATTUNED.get(constellation);
        }

        @Override
        public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == TconEvoCaps.ASTRAL_ATTUNABLE;
        }

        @Override
        public @Nullable <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
            return capability == TconEvoCaps.ASTRAL_ATTUNABLE ? TconEvoCaps.ASTRAL_ATTUNABLE.cast(this) : null;
        }

    }

}
