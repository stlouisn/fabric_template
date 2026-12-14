package dev.mod_id.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class ModNameDataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(final FabricDataGenerator fabricDataGenerator) {

//        GenerateKeyBlockItems.run();
//        GenerateRegisterBlockItems.run();
//        GenerateRegisterFlammables.run();
//        GenerateRegisterStrippables.run();
//        GenerateRegisterCreativeModeTabs.run();

//        final FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
//        pack.addProvider(DatagenPackMetadataGenerator::new);
//        pack.addProvider(DatagenLanguageProvider::new);
//        pack.addProvider(DatagenModelProvider::new);

//        final DatagenBlockTagProvider blockTagProvider = pack.addProvider(DatagenBlockTagProvider::new);
//        pack.addProvider((output, registries) -> new DatagenItemTagProvider(output, registries, blockTagProvider));

//        pack.addProvider(DatagenBlockLootProvider::new);
//        pack.addProvider(DatagenRecipeAdapter::new);
//        pack.addProvider(CreateRecipeAdapter::new);

//        pack.addProvider(DatagenDamageTypeProvider::new);
//        pack.addProvider(DatagenDamageTypeTagProvider::new);

//        @Override
//        public void buildRegistry(RegistrySetBuilder registryBuilder) {
//            registryBuilder.add(Registries.DAMAGE_TYPE, RegisterDamageTypes::bootstrap);
//        }
    }
}
