package dev.better_withered_mobs.datagen.builder;

import java.util.concurrent.CompletableFuture;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;

@SuppressWarnings({"SameParameterValue", "unused"})
public abstract class DatagenDispenseBehaviorBuilder extends FabricDynamicRegistryProvider {

    protected DatagenDispenseBehaviorBuilder(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }



    @Override
    public String getName() {
        return "Dispense Behaviors Provider";
    }
}
