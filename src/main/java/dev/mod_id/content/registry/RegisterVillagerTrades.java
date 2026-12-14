package dev.mod_id.content.registry;

import dev.mod_id.content.key.KeyVillagerTrades;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;

public final class RegisterVillagerTrades {

    public static void init() {
    }

    public static void bootstrap(BootstrapContext<VillagerTrade> context) {
        final VillagerTrade trade = VillagerTrade.builder(new TradeCost(Items.EMERALD, 8), new ItemStackTemplate(Items.DIAMOND_BLOCK, 1), 2, 20, 0.05F).build();
        context.register(KeyVillagerTrades.VILLAGER_1_TRADE, trade);
        context.register(KeyVillagerTrades.VILLAGER_2_TRADE, trade);
        context.register(KeyVillagerTrades.VILLAGER_3_TRADE, trade);
        context.register(KeyVillagerTrades.VILLAGER_4_TRADE, trade);
        context.register(KeyVillagerTrades.VILLAGER_5_TRADE, trade);
    }
}
