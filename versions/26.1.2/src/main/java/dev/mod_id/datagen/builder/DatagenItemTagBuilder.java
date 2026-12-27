package dev.mod_id.datagen.builder;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

@SuppressWarnings({"SameParameterValue", "unused"})
public abstract class DatagenItemTagBuilder extends FabricTagsProvider.ItemTagsProvider {

    private static final Set<TagKey<Block>> IGNORED_BLOCK_TAGS = Set.of(
        BlockTags.AIR,
        BlockTags.ALL_HANGING_SIGNS,
        BlockTags.ALL_SIGNS,
        BlockTags.ANCIENT_CITY_REPLACEABLE,
        BlockTags.ANIMALS_SPAWNABLE_ON,
        BlockTags.ARMADILLO_SPAWNABLE_ON,
        BlockTags.AXOLOTLS_SPAWNABLE_ON,
        BlockTags.AZALEA_GROWS_ON,
        BlockTags.AZALEA_ROOT_REPLACEABLE,
        BlockTags.BADLANDS_TERRACOTTA,
        BlockTags.BASE_STONE_NETHER,
        BlockTags.BASE_STONE_OVERWORLD,
        BlockTags.BATS_SPAWNABLE_ON,
        BlockTags.BEACON_BASE_BLOCKS,
        BlockTags.BEE_ATTRACTIVE,
        BlockTags.BEE_GROWABLES,
        BlockTags.BEEHIVES,
        BlockTags.BENEATH_BAMBOO_PODZOL_REPLACEABLE,
        BlockTags.BENEATH_TREE_PODZOL_REPLACEABLE,
        // BlockTags.BLOCKS_DOLPHIN_JUMP,
        // BlockTags.BLOCKS_FLUID_FLOW,
        // BlockTags.BLOCKS_LAVA_FIRE_SPREAD,
        // BlockTags.BLOCKS_MOTION,
        // BlockTags.BLOCKS_MOTION_IN_HEIGHTMAP,
        // BlockTags.BLOCKS_MOTION_IN_HEIGHTMAP_NO_LEAVES,
        // BlockTags.BLOCKS_MOTION_NO_LEAVES,
        BlockTags.BLOCKS_WIND_CHARGE_EXPLOSIONS,
        BlockTags.CAMEL_SAND_STEP_SOUND_BLOCKS,
        BlockTags.CAMELS_SPAWNABLE_ON,
        BlockTags.CAMPFIRES,
        BlockTags.CAN_GLIDE_THROUGH,
        BlockTags.CANDLE_CAKES,
        // BlockTags.CANNOT_PLACE_BASALT_PILLAR_ON,
        BlockTags.CANNOT_REPLACE_BELOW_TREE_TRUNK,
        BlockTags.CANNOT_SUPPORT_KELP,
        BlockTags.CANNOT_SUPPORT_SEAGRASS,
        BlockTags.CANNOT_SUPPORT_SNOW_LAYER,
        // BlockTags.CAT_DOES_NOT_TELEPORT_TO,
        // BlockTags.CATS_CAN_LIE_ON,
        // BlockTags.CATS_CAN_SIT_ON,
        BlockTags.CAULDRONS,
        // BlockTags.CAUSES_CONTINUOUS_GEYSER_ERUPTIONS,
        // BlockTags.CAUSES_PERIODIC_GEYSER_ERUPTIONS,
        // BlockTags.CAUSES_SUFFOCATION,
        BlockTags.CAVE_VINES,
        BlockTags.CEILING_HANGING_SIGNS,
        BlockTags.CLIMBABLE,
        BlockTags.COMBINATION_STEP_SOUND_BLOCKS,
        // BlockTags.CONDUIT_EFFECT_BLOCK,
        // BlockTags.CONSUMABLE_DOES_NOT_TELEPORT_TO,
        // BlockTags.CONVERTIBLE_TO_MUD,
        BlockTags.CORAL_BLOCKS,
        BlockTags.CORAL_PLANTS,
        BlockTags.CORALS,
        BlockTags.CROPS,
        BlockTags.CRYSTAL_SOUND_BLOCKS,
        // BlockTags.CUSHION_USES_COLLISION_SHAPE,
        // BlockTags.DANGEROUS_FOR_TELEPORTATION,
        BlockTags.DEEPSLATE_ORE_REPLACEABLES,
        // BlockTags.DEFAULT_IMMUNE_TO,
        BlockTags.DOES_NOT_BLOCK_HOPPERS,
        BlockTags.DRAGON_IMMUNE,
        BlockTags.DRAGON_TRANSPARENT,
        BlockTags.DRIPSTONE_REPLACEABLE,
        BlockTags.EDIBLE_FOR_SHEEP,
        BlockTags.ENABLES_BUBBLE_COLUMN_DRAG_DOWN,
        BlockTags.ENABLES_BUBBLE_COLUMN_PUSH_UP,
        BlockTags.ENCHANTMENT_POWER_PROVIDER,
        BlockTags.ENCHANTMENT_POWER_TRANSMITTER,
        // BlockTags.ENDERMAN_DOES_NOT_TELEPORT_TO,
        BlockTags.ENDERMAN_HOLDABLE,
        // BlockTags.ENTITIES_CAN_TELEPORT_TO,
        BlockTags.FALL_DAMAGE_RESETTING,
        BlockTags.FEATURES_CANNOT_REPLACE,
        BlockTags.FIRE,
        BlockTags.FLOWER_POTS,
        BlockTags.FOREST_ROCK_CAN_PLACE_ON,
        // BlockTags.FOX_IMMUNE_TO,
        BlockTags.FOXES_SPAWNABLE_ON,
        BlockTags.FROG_PREFER_JUMP_TO,
        BlockTags.FROGS_SPAWNABLE_ON,
        BlockTags.GEODE_INVALID_BLOCKS,
        BlockTags.GOATS_SPAWNABLE_ON,
        BlockTags.GROWS_CROPS,
        BlockTags.GUARDED_BY_PIGLINS,
        BlockTags.HAPPY_GHAST_AVOIDS,
        // BlockTags.HEIGHT_SPECIFIC_ORE_REPLACEABLES,
        BlockTags.HOGLIN_REPELLENTS,
        BlockTags.HUGE_BROWN_MUSHROOM_CAN_PLACE_ON,
        BlockTags.HUGE_RED_MUSHROOM_CAN_PLACE_ON,
        BlockTags.ICE,
        // BlockTags.ICE_MELTS_WHEN_DESTROYED_ABOVE,
        BlockTags.ICE_SPIKE_REPLACEABLE,
        BlockTags.IMPERMEABLE,
        BlockTags.INCORRECT_FOR_COPPER_TOOL,
        BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
        BlockTags.INCORRECT_FOR_GOLD_TOOL,
        BlockTags.INCORRECT_FOR_IRON_TOOL,
        BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
        BlockTags.INCORRECT_FOR_STONE_TOOL,
        BlockTags.INCORRECT_FOR_WOODEN_TOOL,
        BlockTags.INFINIBURN_END,
        BlockTags.INFINIBURN_NETHER,
        BlockTags.INFINIBURN_OVERWORLD,
        BlockTags.INSIDE_STEP_SOUND_BLOCKS,
        BlockTags.INVALID_SPAWN_INSIDE,
        BlockTags.LAVA_POOL_STONE_CANNOT_REPLACE,
        BlockTags.LUSH_GROUND_REPLACEABLE,
        BlockTags.MAINTAINS_FARMLAND,
        BlockTags.MANGROVE_LOGS_CAN_GROW_THROUGH,
        BlockTags.MANGROVE_ROOTS_CAN_GROW_THROUGH,
        BlockTags.MINEABLE_WITH_AXE,
        BlockTags.MINEABLE_WITH_HOE,
        BlockTags.MINEABLE_WITH_PICKAXE,
        BlockTags.MINEABLE_WITH_SHOVEL,
        BlockTags.MOB_INTERACTABLE_DOORS,
        BlockTags.MOOSHROOMS_SPAWNABLE_ON,
        BlockTags.MOSS_REPLACEABLE,
        BlockTags.NEEDS_DIAMOND_TOOL,
        BlockTags.NEEDS_IRON_TOOL,
        BlockTags.NEEDS_STONE_TOOL,
        // BlockTags.NETHER_PORTAL_FRAME,
        BlockTags.NYLIUM,
        BlockTags.OCCLUDES_VIBRATION_SIGNALS,
        BlockTags.OVERRIDES_MUSHROOM_LIGHT_REQUIREMENT,
        BlockTags.OVERWORLD_NATURAL_LOGS,
        BlockTags.PARROTS_SPAWNABLE_ON,
        // BlockTags.POLAR_BEAR_IMMUNE_TO,
        BlockTags.POLAR_BEARS_SPAWNABLE_ON_ALTERNATE,
        BlockTags.PORTALS,
        BlockTags.PRESSURE_PLATES,
        BlockTags.PREVENT_MOB_SPAWNING_INSIDE,
        BlockTags.PREVENTS_NEARBY_LEAF_DECAY,
        BlockTags.RABBITS_SPAWNABLE_ON,
        BlockTags.REPLACEABLE,
        BlockTags.REPLACEABLE_BY_MUSHROOMS,
        BlockTags.REPLACEABLE_BY_TREES,
        // BlockTags.REQUIRED_FOR_POPLAR_LEAF_AMBIENCE,
        // BlockTags.SCULK_GROWTH_INHIBITORS,
        BlockTags.SCULK_REPLACEABLE,
        BlockTags.SCULK_REPLACEABLE_WORLD_GEN,
        // BlockTags.SHEARS_EXTREME_BREAKING_SPEED,
        // BlockTags.SHEARS_MAJOR_BREAKING_SPEED,
        // BlockTags.SHEARS_MINOR_BREAKING_SPEED,
        // BlockTags.SHULKER_DOES_NOT_TELEPORT_TO,
        BlockTags.SNAPS_GOAT_HORN,
        BlockTags.SNIFFER_DIGGABLE_BLOCK,
        BlockTags.SNIFFER_EGG_HATCH_BOOST,
        BlockTags.SNOW,
        // BlockTags.SNOW_GOLEM_IMMUNE_TO,
        BlockTags.SOUL_SPEED_BLOCKS,
        // BlockTags.SPEEDS_UP_ZOMBIE_VILLAGER_CURING,
        // BlockTags.SPELEOTHEMS,
        BlockTags.STANDING_SIGNS,
        BlockTags.STONE_ORE_REPLACEABLES,
        BlockTags.STONE_PRESSURE_PLATES,
        // BlockTags.STRAY_IMMUNE_TO,
        BlockTags.STRIDER_WARM_BLOCKS,
        BlockTags.SUBSTRATE_OVERWORLD,
        // BlockTags.SULFUR_SPIKE_REPLACEABLE,
        BlockTags.SUPPORT_OVERRIDE_CACTUS_FLOWER,
        BlockTags.SUPPORT_OVERRIDE_SNOW_LAYER,
        BlockTags.SUPPORTS_AZALEA,
        BlockTags.SUPPORTS_BAMBOO,
        BlockTags.SUPPORTS_BIG_DRIPLEAF,
        BlockTags.SUPPORTS_CACTUS,
        BlockTags.SUPPORTS_CHORUS_FLOWER,
        BlockTags.SUPPORTS_CHORUS_PLANT,
        BlockTags.SUPPORTS_COCOA,
        BlockTags.SUPPORTS_CRIMSON_FUNGUS,
        BlockTags.SUPPORTS_CRIMSON_ROOTS,
        BlockTags.SUPPORTS_CROPS,
        BlockTags.SUPPORTS_DRY_VEGETATION,
        BlockTags.SUPPORTS_FROGSPAWN,
        BlockTags.SUPPORTS_HANGING_MANGROVE_PROPAGULE,
        BlockTags.SUPPORTS_LILY_PAD,
        BlockTags.SUPPORTS_MANGROVE_PROPAGULE,
        BlockTags.SUPPORTS_MELON_STEM,
        BlockTags.SUPPORTS_MELON_STEM_FRUIT,
        BlockTags.SUPPORTS_NETHER_SPROUTS,
        BlockTags.SUPPORTS_NETHER_WART,
        BlockTags.SUPPORTS_PUMPKIN_STEM,
        BlockTags.SUPPORTS_PUMPKIN_STEM_FRUIT,
        BlockTags.SUPPORTS_SMALL_DRIPLEAF,
        BlockTags.SUPPORTS_STEM_CROPS,
        BlockTags.SUPPORTS_STEM_FRUIT,
        BlockTags.SUPPORTS_SUGAR_CANE,
        BlockTags.SUPPORTS_SUGAR_CANE_ADJACENTLY,
        BlockTags.SUPPORTS_VEGETATION,
        BlockTags.SUPPORTS_WARPED_FUNGUS,
        BlockTags.SUPPORTS_WARPED_ROOTS,
        BlockTags.SUPPORTS_WITHER_ROSE,
        // BlockTags.SUPPRESSES_BOUNCE,
        BlockTags.SWORD_EFFICIENT,
        BlockTags.SWORD_INSTANTLY_MINES,
        BlockTags.TRAIL_RUINS_REPLACEABLE,
        BlockTags.TRIGGERS_AMBIENT_DESERT_DRY_VEGETATION_BLOCK_SOUNDS,
        BlockTags.TRIGGERS_AMBIENT_DESERT_SAND_BLOCK_SOUNDS,
        BlockTags.TRIGGERS_AMBIENT_DRIED_GHAST_BLOCK_SOUNDS,
        // BlockTags.TURNS_INTO_DIRT_PATH,
        // BlockTags.TURNS_INTO_FARMLAND,
        // BlockTags.UNCARVABLE,
        BlockTags.UNDERWATER_BONEMEALS,
        BlockTags.UNSTABLE_BOTTOM_CENTER,
        BlockTags.VALID_SPAWN,
        BlockTags.VIBRATION_RESONATORS,
        // BlockTags.VILLAGER_BABIES_CAN_JUMP_ON_BED,
        // BlockTags.VILLAGERS_CAN_SLEEP_ON_BED,
        BlockTags.WALL_CORALS,
        BlockTags.WALL_HANGING_SIGNS,
        BlockTags.WALL_POST_OVERRIDE,
        BlockTags.WALL_SIGNS,
        // BlockTags.WASHED_AWAY_BY_FLUIDS,
        BlockTags.WITHER_IMMUNE,
        // BlockTags.WITHER_SKELETON_IMMUNE_TO,
        BlockTags.WITHER_SUMMON_BASE_BLOCKS,
        BlockTags.WOLVES_SPAWNABLE_ON
    );

    private final Set<TagKey<Block>> ignoredBlockTags = new HashSet<>(IGNORED_BLOCK_TAGS);

    private final DatagenBlockTagBuilder blockTagProvider;

    protected DatagenItemTagBuilder(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture, DatagenBlockTagBuilder blockTagProvider) {
        super(output, completableFuture, blockTagProvider);
        this.blockTagProvider = blockTagProvider;
    }

    /**
     * Prevents a block tag from being mirrored to an item tag with the same location. Call this from the provider
     * constructor.
     */
    protected final void ignoreBlockTag(TagKey<Block> tag) {
        ignoredBlockTags.add(tag);
    }

    /**
     * Prevents multiple block tags from being mirrored to item tags with the same locations. Call this from the provider
     * constructor.
     */
    @SafeVarargs
    protected final void ignoreBlockTags(TagKey<Block>... tags) {
        for (TagKey<Block> tag : tags)
            ignoreBlockTag(tag);
    }

    protected abstract void addItemTags(HolderLookup.Provider provider);

    @Override
    protected final void addTags(HolderLookup.Provider provider) {
        for (TagKey<Block> blockTag : blockTagProvider.declaredTags()) {
            if (ignoredBlockTags.contains(blockTag)) {
                continue;
            }
            final TagKey<Item> itemTag = TagKey.create(Registries.ITEM, blockTag.location());
            copy(blockTag, itemTag);
        }
        addItemTags(provider);
    }

    @Override
    protected CompletableFuture<HolderLookup.Provider> createContentsProvider() {
        return blockTagProvider.contentsGetter().thenCompose(_ -> super.createContentsProvider());
    }

    @Override
    public String getName() {
        return "Item Tags Provider";
    }
}
