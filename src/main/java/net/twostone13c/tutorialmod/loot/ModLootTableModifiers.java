package net.twostone13c.tutorialmod.loot;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetEnchantmentsFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.twostone13c.tutorialmod.enchantment.ModEnchantments;

public final class ModLootTableModifiers {
	private ModLootTableModifiers() {
	}
	
	public static void register() {
		LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
			if (key.equals(ModLootTables.STRONGHOLD_CORRIDOR) && source.isBuiltin()) {
				var enchantment = registries.lookupOrThrow(Registries.ENCHANTMENT)
						.getOrThrow(ModEnchantments.EXP_DUPLICATOR);
				tableBuilder.withPool(LootPool.lootPool()
						.when(LootItemRandomChanceCondition.randomChance(0.1F))
						.add(LootItem.lootTableItem(Items.ENCHANTED_BOOK)
								.apply(new SetEnchantmentsFunction.Builder()
										.withEnchantment(enchantment, UniformGenerator.between(1, 4)))));
			}
		});
	}
}