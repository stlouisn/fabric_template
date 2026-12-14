package dev.mod_id.content.registry;

import dev.mod_id.content.key.KeyBlocks;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public final class RegisterBlocks {

    public static final Block BLOCK = register(
        KeyBlocks.BLOCK_ID,
        Block::new,
        BlockBehaviour.Properties.ofFullCopy(Blocks.SOUL_FIRE)
    );

    public static void init() {
    }

    /**
     * Registers a block using the given key, factory, and block properties.
     */
    private static <T extends Block> T register(ResourceKey<Block> key, Function<BlockBehaviour.Properties, T> factory, BlockBehaviour.Properties properties) {
        return (T) Blocks.register(key, factory::apply, properties);
    }
}
