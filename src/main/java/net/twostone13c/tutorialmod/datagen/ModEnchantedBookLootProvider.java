package net.twostone13c.tutorialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableSubProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetEnchantmentsFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.twostone13c.tutorialmod.enchantment.ModEnchantments;
import net.twostone13c.tutorialmod.loot.ModLootTables;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class ModEnchantedBookLootProvider extends SimpleFabricLootTableSubProvider {
	private final CompletableFuture<HolderLookup.Provider> registriesFuture;
	
	public ModEnchantedBookLootProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture, LootContextParamSets.CHEST);
		this.registriesFuture = registriesFuture;
	}
	
	@Override
	public void generate(BiConsumer<net.minecraft.resources.ResourceKey<LootTable>, LootTable.Builder> exporter) {
		Holder<Enchantment> enchantment = registriesFuture.join().lookupOrThrow(Registries.ENCHANTMENT)
				.getOrThrow(ModEnchantments.EXP_DUPLICATOR);
		exporter.accept(ModLootTables.EXP_DUPLICATOR_BOOK, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.exactly(1))
						.add(LootItem.lootTableItem(Items.ENCHANTED_BOOK)
								.apply(new SetEnchantmentsFunction.Builder()
										.withEnchantment(enchantment, ContextIntProviders.exactly(1))))
						.add(LootItem.lootTableItem(Items.ENCHANTED_BOOK)
								.apply(new SetEnchantmentsFunction.Builder()
										.withEnchantment(enchantment, ContextIntProviders.exactly(2))))
						.add(LootItem.lootTableItem(Items.ENCHANTED_BOOK)
								.apply(new SetEnchantmentsFunction.Builder()
										.withEnchantment(enchantment, ContextIntProviders.exactly(3))))
						.add(LootItem.lootTableItem(Items.ENCHANTED_BOOK)
								.apply(new SetEnchantmentsFunction.Builder()
										.withEnchantment(enchantment, ContextIntProviders.exactly(4))))));
	}
}