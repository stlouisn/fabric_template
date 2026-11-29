package dev.mod_id.content.registry;

import dev.mod_id.client.CopperFireClient;
import dev.mod_id.content.block.CopperFireBlock;
import dev.mod_id.content.key.KeyBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;

public final class RegisterBlocks {

    public static final Block COPPER_FIRE = register(
        KeyBlocks.COPPER_FIRE,
        CopperFireBlock::new,
        BlockBehaviour.Properties.ofFullCopy(Blocks.SOUL_FIRE)
    );

    public static final Block CUPRIC_WALL_TORCH = register(
        KeyBlocks.CUPRIC_WALL_TORCH,
        properties -> new WallTorchBlock(CopperFireClient.COPPER_FLAME, properties),
        wallVariant(RegisterBlockItems.CUPRIC_TORCH, true)
            .noCollision()
            .instabreak()
            .lightLevel(state -> 10)
            .sound(SoundType.WOOD)
            .pushReaction(PushReaction.POPPED)
    );

    public static void init() {
    }

    @SuppressWarnings("SameParameterValue")
    private static BlockBehaviour.Properties wallVariant(Block standingBlock, boolean copyName) {
        BlockBehaviour.Properties wallProperties = BlockBehaviour.Properties.of().overrideLootTable(standingBlock.getLootTable());
        if (copyName) {
            wallProperties = wallProperties.overrideDescription(standingBlock.getDescriptionId());
        }
        return wallProperties;
    }

    /**
     * Registers a block using the given key, factory, and block properties.
     */
    private static <T extends Block> T register(ResourceKey<Block> key, Function<BlockBehaviour.Properties, T> factory, BlockBehaviour.Properties properties) {
        return (T) Blocks.register(key, factory::apply, properties);
    }
}
