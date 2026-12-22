package net.javamodder.steelmod.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.javamodder.steelmod.SteelMod;
import net.javamodder.steelmod.block.ModBlocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup STEEL_GROUP = Registry.register(Registries.ITEM_GROUP,
            new Identifier(SteelMod.MOD_ID, "steel"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.steel"))
                    .icon(() -> new ItemStack(ModItems.STEELINGOT)).entries((displayContext, entries) -> {
                        entries.add(ModItems.STEELINGOT);
                        entries.add(ModItems.STEELUPGRADE);

                        entries.add(ModBlocks.STEELBLOCK);

                        entries.add(ModItems.STEELPICKAXE);
                        entries.add(ModItems.STEELAXE);
                        entries.add(ModItems.STEELSHOVEL);
                        entries.add(ModItems.STEELHOE);
                        entries.add(ModItems.STEELSWORD);

                        entries.add(ModItems.STEELHELMET);
                        entries.add(ModItems.STEELCHESTPLATE);
                        entries.add(ModItems.STEELLEGGINGS);
                        entries.add(ModItems.STEELBOOTS);

                    }).build());

    public static void registerItemGroups() {
        SteelMod.LOGGER.info("REGISTERING CUSTOM ITEM GROUP FOR " + SteelMod.MOD_ID);
    }
}
