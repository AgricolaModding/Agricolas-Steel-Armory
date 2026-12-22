package net.javamodder.steelmod.util;

import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
import net.javamodder.steelmod.item.ModItems;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.util.Identifier;

public class ModLootTableModifiers {
    private static final Identifier STRONGHOLD_ID_1 =
            new Identifier("minecraft", "chests/stronghold_corridor");
    private static final Identifier STRONGHOLD_ID_2 =
            new Identifier("minecraft", "chests/stronghold_corridor");
    private static final Identifier STRONGHOLD_ID_3 =
            new Identifier("minecraft", "chests/stronghold_crossing");

    public static void modifyLootTables() {
        LootTableEvents.MODIFY.register((resourceManager, lootManager, id, tableBuilder, source) -> {
            if(STRONGHOLD_ID_1.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(0.1f)) //10% drop rate
                        .with(ItemEntry.builder(ModItems.STEELUPGRADE))
                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f,1.0f)).build()); //1-1 item
                tableBuilder.pool(poolBuilder.build());
            }
            if(STRONGHOLD_ID_2.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(0.35f)) //35% drop rate
                        .with(ItemEntry.builder(ModItems.STEELINGOT))
                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f,1.0f)).build()); //1-1 item
                tableBuilder.pool(poolBuilder.build());
            }
            if(STRONGHOLD_ID_3.equals(id)) {
                LootPool.Builder poolBuilder = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(1.0f)) //100% drop rate
                        .with(ItemEntry.builder(ModItems.STEELUPGRADE))
                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f,1.0f)).build()); //1-1 item
                tableBuilder.pool(poolBuilder.build());
            }
        });
    }
}
