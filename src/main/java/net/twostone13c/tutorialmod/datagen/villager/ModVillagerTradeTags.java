package net.twostone13c.tutorialmod.datagen.villager;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.VillagerTradeTags;
import net.minecraft.world.item.trading.VillagerTrade;

import java.util.concurrent.CompletableFuture;

public class ModVillagerTradeTags extends FabricTagsProvider<VillagerTrade> {
	public ModVillagerTradeTags(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, Registries.VILLAGER_TRADE, registryLookupFuture);
	}
	
	@Override
	protected void addTags(HolderLookup.Provider registries) {
		getOrCreateRawBuilder(VillagerTradeTags.FARMER_LEVEL_1)
				.add(tradeElement(ModVillagerTrades.FARMER_1_EMERALD_STRAWBERRY))
				.add(tradeElement(ModVillagerTrades.FARMER_1_EMERALD_STRAWBERRY_SEEDS))
				.add(tradeElement(ModVillagerTrades.FARMER_1_DIAMOND_STRAWBERRY_SEEDS));
		
		getOrCreateRawBuilder(VillagerTradeTags.FARMER_LEVEL_2)
				.add(tradeElement(ModVillagerTrades.FARMER_2_EMERALD_HONEY_BERRIES));
		
		getOrCreateRawBuilder(VillagerTradeTags.MASON_LEVEL_1)
				.add(tradeElement(ModVillagerTrades.MASON_1_FLUORITE_CHISEL));
		
		getOrCreateRawBuilder(VillagerTradeTags.LIBRARIAN_LEVEL_1)
				.add(tradeElement(ModVillagerTrades.LIBRARIAN_1_FLUORITE_ENCHANTED_BOOK));
		
		getOrCreateRawBuilder(VillagerTradeTags.TOOLSMITH_LEVEL_1)
				.add(tradeElement(ModVillagerTrades.TOOLSMITH_1_IRON_FLUORITE));
		
		getOrCreateRawBuilder(VillagerTradeTags.ARMORER_LEVEL_3)
				.add(tradeElement(ModVillagerTrades.ARMORER_3_DIAMOND_FLUORITE_CHEST_PLATE));
		
		getOrCreateRawBuilder(VillagerTradeTags.WEAPONSMITH_LEVEL_2)
				.add(tradeElement(ModVillagerTrades.WEAPONSMITH_2_BOW_KAUPEN_BOW));
		
		getOrCreateRawBuilder(VillagerTradeTags.WEAPONSMITH_LEVEL_3)
				.add(tradeElement(ModVillagerTrades.WEAPONSMITH_3_ECHO_SHARD_SCULKBEAM_STAFF))
				.add(tradeElement(ModVillagerTrades.WEAPONSMITH_3_SOUL_SAND_SPECTRE_STAFF));
	}
	
	private static TagEntry tradeElement(ResourceKey<VillagerTrade> tradeKey) {
		return TagEntry.element(tradeKey.identifier());
	}
}
