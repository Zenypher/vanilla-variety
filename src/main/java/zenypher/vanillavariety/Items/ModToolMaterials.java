package zenypher.vanillavariety.Items;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import zenypher.vanillavariety.VanillaVariety;

public class ModToolMaterials {
    public static final TagKey<Item> REPAIRS_ONYX_ARMOR = TagKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath(VanillaVariety.MOD_ID, "repairs_onyx_armor"));

    public static final ToolMaterial ONYX_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            512,
            8.0f,
            1.5f,
            22,
            REPAIRS_ONYX_ARMOR
    );
}
