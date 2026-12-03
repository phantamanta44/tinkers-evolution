package xyz.phanta.tconevo.artifact;

import com.google.gson.JsonObject;
import org.jspecify.annotations.Nullable;
import st.evening.mc.prelude.api.util.data.JsonHelper;
import xyz.phanta.tconevo.TconEvoConfig;
import xyz.phanta.tconevo.TconEvoMod;
import xyz.phanta.tconevo.artifact.type.ArtifactType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

public class ArtifactLoader {

    @Nullable
    private Path artifactDir;

    public void setArtifactDir(Path artifactDir) {
        if (this.artifactDir != null) {
            throw new IllegalStateException("Artifact directory is already set!");
        }
        this.artifactDir = artifactDir;
    }

    public void loadArtifacts() {
        if (artifactDir == null) {
            throw new IllegalStateException("Artifact directory is not set!");
        }
        if (TconEvoConfig.artifacts.enabled) {
            TconEvoMod.LOGGER.info("Loading artifacts...");
            try {
                try (final Stream<Path> candPaths = Files.list(artifactDir)) {
                    final List<Artifact<?>> artifacts = new ArrayList<>();
                    candPaths.forEach(path -> {
                        if (!path.getFileName().toString().endsWith(".json")) return;
                        TconEvoMod.LOGGER.debug("Loading artifact file: {}", path);
                        String artifactId;
                        try {
                            artifactId = path.getFileName().toString();
                            artifactId = artifactId.substring(0, artifactId.length() - 5); // strip off .json extension
                        } catch (Exception e) { // better safe than sorry
                            TconEvoMod.LOGGER.warn("Encountered exception while parsing artifact ID for file: {}", path, e);
                            return;
                        }
                        try {
                            JsonObject dto = JsonHelper.INSTANCE.getParser().parse(Files.newBufferedReader(path)).getAsJsonObject();
                            final Artifact<?> artifact = TconEvoMod.PROXY.getArtifactRegistry().getTypeRegistry().parseArtifact(artifactId, dto);
                            if (artifact != null) {
                                artifacts.add(artifact);
                            }
                        } catch (ArtifactType.BuildingException e) {
                            TconEvoMod.LOGGER.warn("Failed to load artifact \"{}\": {}", artifactId, e.getMessage());
                        } catch (Exception e) {
                            TconEvoMod.LOGGER.warn("Encountered exception while loading artifact: {}", artifactId, e);
                        }
                    });
                    TconEvoMod.PROXY.getArtifactRegistry().registerArtifacts(artifacts);
                }
            } catch (IOException e) {
                TconEvoMod.LOGGER.error("Encountered exception while loading artifacts!", e);
                TconEvoMod.PROXY.getArtifactRegistry().registerArtifacts(Collections.emptyList());
            }
        }
    }

}
