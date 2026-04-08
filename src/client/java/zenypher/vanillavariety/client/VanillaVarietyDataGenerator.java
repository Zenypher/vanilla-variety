package zenypher.vanillavariety.client;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import zenypher.vanillavariety.client.models.VanillaVarietyModelProvider;
import zenypher.vanillavariety.client.recipes.VanillaVarietyRecipeProvider;

public class VanillaVarietyDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(VanillaVarietyRecipeProvider::new);
		pack.addProvider(VanillaVarietyModelProvider::new);
	}
}
