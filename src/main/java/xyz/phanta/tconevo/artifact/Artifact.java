package xyz.phanta.tconevo.artifact;

import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import org.jspecify.annotations.Nullable;
import xyz.phanta.tconevo.TconEvoMod;
import xyz.phanta.tconevo.artifact.type.ArtifactType;

import java.util.Collection;
import java.util.Objects;
import java.util.Random;

public class Artifact<T> extends LootEntry {

    private final ArtifactType<T> type;
    private final T spec;
    private @Nullable ItemStack stack;
    private @Nullable Boolean valid = null;

    public Artifact(String id, ArtifactType<T> type, T spec, int weight) {
        super(weight, 0, new LootCondition[] {TconEvoMod.PROXY.getArtifactRegistry().getLootCondition(id)}, id);
        this.type = type;
        this.spec = spec;
    }

    public void initialize() throws ArtifactType.BuildingException {
        if (valid != null) {
            throw new IllegalStateException("Artifact is already initialized: " + getEntryName());
        }
        try {
            stack = type.buildArtifact(spec);
        } catch (ArtifactType.BuildingException e) {
            valid = false;
            throw e;
        }
        valid = true;
    }

    public boolean isValid() {
        return stack != null && !stack.isEmpty();
    }

    public ItemStack newStack() {
        if (valid == null) {
            TconEvoMod.LOGGER.warn("Artifact was used before it was initialized: {}", getEntryName(), new IllegalStateException());
            return ItemStack.EMPTY;
        }
        return valid ? Objects.requireNonNull(stack).copy() : ItemStack.EMPTY;
    }

    @Override
    public void addLoot(Collection<ItemStack> stacks, Random rand, LootContext context) {
        if (valid == null) {
            TconEvoMod.LOGGER.warn("Artifact was used before it was initialized: {}", getEntryName(), new IllegalStateException());
        } else if (valid) {
            stacks.add(Objects.requireNonNull(stack).copy());
        }
    }

    @Override
    protected void serialize(JsonObject json, JsonSerializationContext context) {
        type.serialize(spec, json);
    }

}
