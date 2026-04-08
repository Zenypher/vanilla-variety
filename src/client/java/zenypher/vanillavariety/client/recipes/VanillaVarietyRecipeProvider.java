package zenypher.vanillavariety.client.recipes;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import zenypher.vanillavariety.Items.ModItems;

import java.util.concurrent.CompletableFuture;

public class VanillaVarietyRecipeProvider extends FabricRecipeProvider {
    public VanillaVarietyRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

                shaped(RecipeCategory.MISC, ModItems.ONYX_PICKAXE).pattern("ooo").pattern(" s ").pattern(" s ").define('o', ModItems.ONYX).define('s', Items.STICK).unlockedBy(getHasName(ModItems.ONYX), has(ModItems.ONYX)).save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "VanillaVarietyRecipeProvider";
    }
}
