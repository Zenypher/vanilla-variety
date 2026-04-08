package zenypher.vanillavariety.client.models;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import zenypher.vanillavariety.Items.ModItems;

public class VanillaVarietyModelProvider extends FabricModelProvider {
    public VanillaVarietyModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
    }

    @Override
    public String getName() {
        return "Vanilla Variety Models";
    }
}
