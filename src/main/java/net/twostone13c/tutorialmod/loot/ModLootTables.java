package net.twostone13c.tutorialmod.loot;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;
import net.twostone13c.tutorialmod.TutorialMod;

public final class ModLootTables {
	public static final ResourceKey<LootTable> EXP_DUPLICATOR_BOOK = ResourceKey.create(Registries.LOOT_TABLE,
			TutorialMod.id("enchantments/exp_duplicator_book"));
	public static final ResourceKey<LootTable> STRONGHOLD_CORRIDOR = ResourceKey.create(Registries.LOOT_TABLE,
			ResourceLocation.fromNamespaceAndPath("minecraft", "chests/stronghold_corridor"));
	
	private ModLootTables() {
	}
}