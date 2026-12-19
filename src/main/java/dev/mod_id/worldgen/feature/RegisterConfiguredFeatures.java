package dev.mod_id.worldgen.feature;

//import dev.mod_id.content.key.KeyFeatures;
//import dev.mod_id.content.registry.RegisterBlockItems;
import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GeodeBlockSettings;
import net.minecraft.world.level.levelgen.GeodeCrackSettings;
import net.minecraft.world.level.levelgen.GeodeLayerSettings;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.GeodeFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public final class RegisterConfiguredFeatures {

    public static void bootstrap(BootstrapContext<Feature> registry) {
        configureRoseQuartzGeode(registry);
    }

    /**
     * Registers the rose quartz geode feature.
     */
    private static void configureRoseQuartzGeode(BootstrapContext<Feature> registry) {
//        registry.register(KeyFeatures.ROSE_QUARTZ_GEODE, new GeodeFeature(new GeodeBlockSettings(BlockStateProvider.holderOf(Blocks.AIR), BlockStateProvider.holderOf(RegisterBlockItems.ROSE_QUARTZ_BLOCK), BlockStateProvider.holderOf(RegisterBlockItems.BUDDING_ROSE_QUARTZ), BlockStateProvider.holderOf(Blocks.CALCITE), BlockStateProvider.holderOf(Blocks.NETHERRACK), List.of(RegisterBlockItems.SMALL_ROSE_QUARTZ_BUD.defaultBlockState(), RegisterBlockItems.MEDIUM_ROSE_QUARTZ_BUD.defaultBlockState(), RegisterBlockItems.LARGE_ROSE_QUARTZ_BUD.defaultBlockState(), RegisterBlockItems.ROSE_QUARTZ_CLUSTER.defaultBlockState()), registry.lookup(Registries.BLOCK).getOrThrow(BlockTags.FEATURES_CANNOT_REPLACE), registry.lookup(Registries.BLOCK).getOrThrow(BlockTags.GEODE_INVALID_BLOCKS)), new GeodeLayerSettings(1.7, 2.2, 3.2, 4.2), new GeodeCrackSettings(0.95, 2.0, 2), 0.35, 0.083, true, UniformInt.of(4, 6), UniformInt.of(3, 4), UniformInt.of(1, 2), -16, 16, 0.05, 1));
    }
}
