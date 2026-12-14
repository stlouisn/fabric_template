package dev.mod_id.content.key;

import static dev.mod_id.Constants.resourceLocation;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

public final class KeyBlocks {

    public static final ResourceKey<Block> BLOCK_ID = create("block");

    /**
     * Creates an Item ResourceKey using the mod's resource location for the given path.
     */
    private static ResourceKey<Block> create(String path) {
        return ResourceKey.create(Registries.BLOCK, resourceLocation(path));
    }
}
