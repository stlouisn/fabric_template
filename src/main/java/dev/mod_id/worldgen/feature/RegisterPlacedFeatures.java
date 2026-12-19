package dev.mod_id.worldgen.feature;

//import dev.mod_id.content.key.KeyFeatures;
//import dev.mod_id.content.key.KeyPlacedFeatures;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.RarityFilter;

public final class RegisterPlacedFeatures {

    public static void bootstrap(BootstrapContext<PlacedFeature> registry) {
        HolderGetter<Feature> features = registry.lookup(Registries.FEATURE);
//        placeRoseQuartzGeode(registry, features);
    }

    /**
     * Registers the rose quartz geode placed feature.
     */
//    private static void placeRoseQuartzGeode(BootstrapContext<PlacedFeature> registry, HolderGetter<Feature> features) {
//        PlacementUtils.register(
//            registry,
//            KeyPlacedFeatures.ROSE_QUARTZ_GEODE,
//            features.getOrThrow(KeyFeatures.ROSE_QUARTZ_GEODE),
//            RarityFilter.onAverageOnceEvery(32),
//            InSquarePlacement.spread(),
//            HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(75),
//                VerticalAnchor.absolute(105)),
//            BiomeFilter.biome());
//    }
}
