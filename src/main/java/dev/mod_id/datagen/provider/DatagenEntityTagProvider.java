package dev.mod_id.datagen.provider;

import dev.mod_id.content.tag.TagEntityTypes;
import dev.mod_id.datagen.builder.DatagenEntityTagBuilder;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.entity.EntityTypeIds;
import java.util.concurrent.CompletableFuture;

public final class DatagenEntityTagProvider extends DatagenEntityTagBuilder {

    public DatagenEntityTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {

        builder(TagEntityTypes.COPPER).add(EntityTypeIds.COPPER_GOLEM);
    }
}
