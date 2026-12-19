package dev.mod_id.worldgen.biome;

//import dev.mod_id.worldgen.feature.RegisterPlacedFeatures;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public final class BiomeModifiers {

    public static void init() {
//        addFeature(BiomeSelectors.includeByKey(Biomes.NETHER_WASTES), GenerationStep.Decoration.LOCAL_MODIFICATIONS, RegisterPlacedFeatures.ROSE_QUARTZ_GEODE);
    }

    /**
     * Add a placed feature
     */
    @SuppressWarnings("SameParameterValue")
    private static void addFeature(Predicate<BiomeSelectionContext> biomeKeys, GenerationStep.Decoration step, ResourceKey<PlacedFeature> placedFeatureKey) {
        BiomeModifications.create(placedFeatureKey.identifier()).add(ModificationPhase.ADDITIONS, biomeKeys, ctx -> ctx.getGenerationSettings().addFeature(step, placedFeatureKey));
    }
}
