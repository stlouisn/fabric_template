package dev.mod_id.content.key;

import static dev.mod_id.Constants.resourceLocation;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.trading.VillagerTrade;

public final class KeyVillagerTrades {

    public static final ResourceKey<VillagerTrade> VILLAGER_1_TRADE = create("villager/1/trade");
    public static final ResourceKey<VillagerTrade> VILLAGER_2_TRADE = create("villager/2/trade");
    public static final ResourceKey<VillagerTrade> VILLAGER_3_TRADE = create("villager/3/trade");
    public static final ResourceKey<VillagerTrade> VILLAGER_4_TRADE = create("villager/4/trade");
    public static final ResourceKey<VillagerTrade> VILLAGER_5_TRADE = create("villager/5/trade");

    /**
     * Creates a VillagerTrade ResourceKey using the mod's resource location for the given path.
     */
    private static ResourceKey<VillagerTrade> create(String path) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, resourceLocation(path));
    }

    /**
     * Creates a VillagerTrade ResourceKey for the given namespace and path.
     */
    private static ResourceKey<VillagerTrade> create(String namespace, String path) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, resourceLocation(namespace, path));
    }
}
