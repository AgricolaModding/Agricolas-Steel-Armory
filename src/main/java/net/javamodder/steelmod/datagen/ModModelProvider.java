package net.javamodder.steelmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.javamodder.steelmod.block.ModBlocks;
import net.javamodder.steelmod.item.ModItems;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import net.minecraft.item.ArmorItem;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.STEELBLOCK);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.STEELINGOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.STEELUPGRADE, Models.GENERATED);

        itemModelGenerator.register(ModItems.STEELPICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.STEELAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.STEELSHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.STEELHOE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.STEELSWORD, Models.HANDHELD);

        itemModelGenerator.registerArmor(((ArmorItem) ModItems.STEELHELMET));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.STEELCHESTPLATE));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.STEELLEGGINGS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.STEELBOOTS));
    }
}
