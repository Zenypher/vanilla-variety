package zenypher.vanillavariety.Items;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import zenypher.vanillavariety.VanillaVariety;
import java.util.function.Function;

public class ModItems {
    // Method for registering a new item
    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        // Create a new item key
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(VanillaVariety.MOD_ID, name));

        // Create item instance
        T item = itemFactory.apply(settings.setId(itemKey));

        // Register item
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    // Item instances
    public static final Item SAPPHIRE = register("sapphire", Item::new, new Item.Properties());
    public static final Item ONYX = register("onyx", Item::new, new Item.Properties());
    public static final Item PEARL = register("pearl", Item::new, new Item.Properties());
    public static final Item JADE = register("jade", Item::new, new Item.Properties());
    public static final Item MOONSTONE = register("moonstone", Item::new, new Item.Properties());

    // Pickaxe instance
    public static final Item ONYX_PICKAXE = register("onyx_pickaxe", Item::new, new Item.Properties().pickaxe(ModToolMaterials.ONYX_TOOL_MATERIAL, 1f, 1f));

    // CREATIVE TAB KEY
    public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(VanillaVariety.MOD_ID, "creative_tab"));

    // CREATIVE TAB
    public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.SAPPHIRE)).title(Component.translatable("creativeTab.vanillavariety.items")).displayItems((params, output) -> {
        output.accept(SAPPHIRE);
        output.accept(ONYX);
        output.accept(PEARL);
        output.accept(JADE);
        output.accept(MOONSTONE);
        output.accept(ONYX_PICKAXE);
    }).build();


    public static void initialize() {
        // Register custom creative tab
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);
    }
}
