package net.twostone13c.tutorialmod.loot;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;

public final class ModLootTableModifiers {
	private ModLootTableModifiers() {
	}
	
	public static void register() {
		LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
			if (key.equals(ModLootTables.STRONGHOLD_CORRIDOR) && source.isBuiltin()) {
				tableBuilder.withPool(LootPool.lootPool()
						.when(LootItemRandomChanceCondition.randomChance(0.1F))
						.add(NestedLootTable.lootTableReference(registries.lookupOrThrow(Registries.LOOT_TABLE)
								.getOrThrow(ModLootTables.EXP_DUPLICATOR_BOOK))));
			}
		});
	}
}