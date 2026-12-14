package dev.mod_id.content.tag;

import static dev.mod_id.Constants.resourceLocation;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class TagItems {

    // Conventional Tags
    public static final TagKey<Item> ITEM = create("c", "storage_blocks/item");

    /**
     * Creates an item tag key for the given path.
     */
    private static TagKey<Item> create(String path) {
        return TagKey.create(Registries.ITEM, resourceLocation(path));
    }

    /**
     * Creates an item tag key for the given namespace and path.
     */
    private static TagKey<Item> create(String namespace, String path) {
        return TagKey.create(Registries.ITEM, resourceLocation(namespace, path));
    }
}
