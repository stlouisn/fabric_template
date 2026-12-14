package dev.mod_id.content.registry;

import dev.mod_id.content.key.KeyBlockItems;
import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public final class RegisterBlockItems {

    public static final Block BLOCK_ITEM = register(
        KeyBlockItems.BLOCK_ITEM_ID, Block::new,
        BlockBehaviour.Properties.of()
            .instrument(NoteBlockInstrument.BASEDRUM)
            .mapColor(MapColor.COLOR_BLACK)
            .sound(SoundType.CROP)
            .noCollision()
            .offsetType(BlockBehaviour.OffsetType.XZ)
            .pushReaction(PushReaction.POPPED)
            .instabreak()
            .requiresCorrectToolForDrops()
            .strength(2.0F),
        new Item.Properties()
            .compostable(ContextIntProviders.COMPOSTABLE_MEDIUM));

    public static void init() {
    }

    /**
     * Registers a block and its corresponding BlockItem using its BlockItemId, factory, and block properties.
     */
    private static <T extends Block> T register(BlockItemId id, Function<BlockBehaviour.Properties, T> factory, BlockBehaviour.Properties blockProperties) {
        final Item.Properties itemProperties = new Item.Properties().useBlockDescriptionPrefix();
        return register(id, factory, blockProperties, itemProperties);
    }

    /**
     * Registers a block and its corresponding BlockItem using its BlockItemId, factory, and block and item properties.
     */
    private static <T extends Block> T register(BlockItemId id, Function<BlockBehaviour.Properties, T> factory, BlockBehaviour.Properties blockProperties, Item.Properties itemProperties) {
        final T block = registerBlock(id.block(), factory, blockProperties);
        registerItem(id.item(), properties -> new BlockItem(block, properties), itemProperties.useBlockDescriptionPrefix());
        return block;
    }

    /**
     * Registers a block using the given key, factory, and block properties.
     */
    private static <T extends Block> T registerBlock(ResourceKey<Block> key, Function<BlockBehaviour.Properties, T> factory, BlockBehaviour.Properties properties) {
        return (T) Blocks.register(key, factory::apply, properties);
    }

    /**
     * Registers an item using the given key, factory, and item properties.
     */
    private static void registerItem(ResourceKey<Item> key, Function<Item.Properties, Item> factory, Item.Properties properties) {
        Item item = factory.apply(properties.setId(key));
        if (item instanceof BlockItem blockItem) {
            blockItem.registerBlocks(Item.BY_BLOCK, item);
        }
        Registry.register(BuiltInRegistries.ITEM, key, item);
    }
}
