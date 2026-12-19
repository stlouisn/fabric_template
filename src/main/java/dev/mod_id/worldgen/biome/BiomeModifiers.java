package dev.mod_id.worldgen.biome;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.function.Predicate;

public final class BiomeModifiers {

    public static void init() {
//        addFeature(BiomeSelectors.includeByKey(Biomes.NETHER_WASTES), GenerationStep.Decoration.LOCAL_MODIFICATIONS, RegisterPlacedFeatures.ROSE_QUARTZ_GEODE);
    }

    /**
     * Remove a placed feature
     */
    private static void removeFeature(Predicate<BiomeSelectionContext> biomeKeys, GenerationStep.Decoration step, ResourceKey<PlacedFeature> removedFeatureKey) {
        BiomeModifications.create(removedFeatureKey.identifier()).add(ModificationPhase.REMOVALS, biomeKeys, ctx -> ctx.getGenerationSettings().removeFeature(step, removedFeatureKey));
    }

    /**
     * Add a placed feature
     */
    private static void addFeature(Predicate<BiomeSelectionContext> biomeKeys, GenerationStep.Decoration step, ResourceKey<PlacedFeature> placedFeatureKey) {
        BiomeModifications.create(placedFeatureKey.identifier()).add(ModificationPhase.ADDITIONS, biomeKeys, ctx -> ctx.getGenerationSettings().addFeature(step, placedFeatureKey));
    }

    /**
     * Replace a placed feature
     */
    private static void replaceFeature(Predicate<BiomeSelectionContext> biomeKeys, GenerationStep.Decoration step, ResourceKey<PlacedFeature> removedFeatureKey, ResourceKey<PlacedFeature> placedFeatureKey) {
        BiomeModifications.create(placedFeatureKey.identifier()).add(ModificationPhase.REPLACEMENTS, biomeKeys, ctx -> {
            ctx.getGenerationSettings().removeFeature(step, removedFeatureKey);
            ctx.getGenerationSettings().addFeature(step, placedFeatureKey);
        });
    }
}
