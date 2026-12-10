package dev.better_withered_mobs.datagen.provider;

import dev.better_withered_mobs.content.dispenser.WitheredBoneMealDispenseBehavior;
import dev.better_withered_mobs.content.key.KeyDispenseBehaviors;
import dev.better_withered_mobs.datagen.builder.DatagenDispenseBehaviorBuilder;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class DatagenDispenseBehaviorProvider extends DatagenDispenseBehaviorBuilder {

    public DatagenDispenseBehaviorProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        entries.add(KeyDispenseBehaviors.WITHERED_BONE_MEAL, List.of(WitheredBoneMealDispenseBehavior.INSTANCE));
    }
}
