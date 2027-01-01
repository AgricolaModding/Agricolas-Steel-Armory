package net.javamodder.steelmod.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.javamodder.steelmod.SteelMod;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

import java.util.List;

public class ModItems {
    public static final Item STEELINGOT = registerItem("steelingot", new Item(new FabricItemSettings()));

    public static final Item STEELUPGRADE = registerItem("steelupgrade",
            new SmithingTemplateItem(
                    Text.translatable("item.steelmod.steelupgrade.applies_to").formatted(Formatting.GRAY),
                    Text.translatable("item.steelmod.steelupgrade.ingredients").formatted(Formatting.GRAY),
                    Text.translatable("item.steelmod.steelupgrade.title").formatted(Formatting.GRAY),
                    Text.translatable("item.steelmod.steelupgrade.base_slot").formatted(Formatting.BLUE),
                    Text.translatable("item.steelmod.steelupgrade.additions_slot").formatted(Formatting.BLUE),
                    List.of(
                            new Identifier("item/empty_armor_slot_helmet"),
                            new Identifier("item/empty_armor_slot_chestplate"),
                            new Identifier("item/empty_armor_slot_leggings"),
                            new Identifier("item/empty_armor_slot_boots"),
                            new Identifier("item/empty_slot_sword")
                    ),
                    List.of(
                            new Identifier("item/empty_slot_ingot")
                    )
            )
    );


    public static final Item STEELPICKAXE = registerItem("steelpickaxe",
            new PickaxeItem(ModToolMaterial.STEEL, 1, -2.8f, new FabricItemSettings()));
    public static final Item STEELAXE = registerItem("steelaxe",
            new AxeItem(ModToolMaterial.STEEL, 6, -3.1f, new FabricItemSettings()));
    public static final Item STEELSHOVEL = registerItem("steelshovel",
            new ShovelItem(ModToolMaterial.STEEL, 1.5f, -3.0f, new FabricItemSettings()));
    public static final Item STEELHOE = registerItem("steelhoe",
            new HoeItem(ModToolMaterial.STEEL, -2, -1.0f, new FabricItemSettings()));
    public static final Item STEELSWORD = registerItem("steelsword",
            new SwordItem(ModToolMaterial.STEEL, 3, -2.4f, new FabricItemSettings()));

    public static final Item STEELHELMET = registerItem("steelhelmet",
            new ArmorItem(ModArmorMaterials.STEEL, ArmorItem.Type.HELMET, new FabricItemSettings()));
    public static final Item STEELCHESTPLATE = registerItem("steelchestplate",
            new ArmorItem(ModArmorMaterials.STEEL, ArmorItem.Type.CHESTPLATE, new FabricItemSettings()));
    public static final Item STEELLEGGINGS = registerItem("steelleggings",
            new ArmorItem(ModArmorMaterials.STEEL, ArmorItem.Type.LEGGINGS, new FabricItemSettings()));
    public static final Item STEELBOOTS = registerItem("steelboots",
            new ArmorItem(ModArmorMaterials.STEEL, ArmorItem.Type.BOOTS, new FabricItemSettings()));

    private static void addItemsToIngredientItemGroup(FabricItemGroupEntries entries) {
        entries.add(STEELINGOT);
        entries.add(STEELUPGRADE);
    }
    private static void addItemsToToolsItemGroup(FabricItemGroupEntries entries) {
        entries.add(STEELPICKAXE);
        entries.add(STEELAXE);
        entries.add(STEELSHOVEL);
        entries.add(STEELHOE);
    }
    private static void addItemsToCombatItemGroup(FabricItemGroupEntries entries) {
        entries.add(STEELSWORD);
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(SteelMod.MOD_ID, name), item);
    }

    public static void registerModItems() {
        SteelMod.LOGGER.info("REGISTERING ALL MODDED ITEMS FOR " + SteelMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(ModItems::addItemsToIngredientItemGroup);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(ModItems::addItemsToToolsItemGroup);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(ModItems::addItemsToCombatItemGroup);
    }
}
