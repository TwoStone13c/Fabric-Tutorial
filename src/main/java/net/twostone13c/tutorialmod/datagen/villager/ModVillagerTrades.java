package net.twostone13c.tutorialmod.datagen.villager;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProvider;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.twostone13c.tutorialmod.TutorialMod;
import net.twostone13c.tutorialmod.enchantment.ModEnchantments;
import net.twostone13c.tutorialmod.item.ModItems;

public class ModVillagerTrades {
	public static final ResourceKey<VillagerTrade> FARMER_1_EMERALD_STRAWBERRY = createKey("farmer/1/emerald_strawberry");
	public static final ResourceKey<VillagerTrade> FARMER_1_DIAMOND_STRAWBERRY_SEEDS = createKey("farmer/1/diamond_strawberry_seeds");
	
	public static final ResourceKey<VillagerTrade> FARMER_2_EMERALD_HONEY_BERRIES = createKey("farmer/2/emerald_honey_berries");
	
	public static final ResourceKey<VillagerTrade> MASON_1_FLUORITE_CHISEL = createKey("mason/1/fluorite_chisel");
	public static final ResourceKey<VillagerTrade> LIBRARIAN_1_FLUORITE_ENCHANTED_BOOK = createKey("librarian/1/fluorite_enchanted_book");
	
	public static final ResourceKey<VillagerTrade> FARMER_1_EMERALD_STRAWBERRY_SEEDS = createKey(
			"farmer/1/emerald_strawberry_seeds");
	
	public static final ResourceKey<VillagerTrade> TOOLSMITH_1_IRON_FLUORITE = createKey(
			"toolsmith/1/iron_fluorite");
	public static final ResourceKey<VillagerTrade> ARMORER_3_DIAMOND_FLUORITE_CHEST_PLATE = createKey(
			"armorer/3/diamond_fluorite_chest_plate"
	);
	public static final ResourceKey<VillagerTrade> WEAPONSMITH_2_BOW_KAUPEN_BOW = createKey(
			"weaponsmith/2/bow_kaupen_bow"
	);
	public static final ResourceKey<VillagerTrade> WEAPONSMITH_3_ECHO_SHARD_SCULKBEAM_STAFF = createKey(
			"weaponsmith/3/echo_shard_sculkbeam_staff"
	);
	public static final ResourceKey<VillagerTrade> WEAPONSMITH_3_SOUL_SAND_SPECTRE_STAFF = createKey(
			"weaponsmith/3/soul_sand_spectre_staff"
	);
	
	public static void bootstrap(BootstrapContext<VillagerTrade> context) {
		Holder<Enchantment> expDuplicator = context.lookup(Registries.ENCHANTMENT).getOrThrow(ModEnchantments.EXP_DUPLICATOR);
		var enchantedBook = context.lookup(Registries.ITEM)
				.getOrThrow(Items.ENCHANTED_BOOK.builtInRegistryHolder().unwrapKey().orElseThrow());
		ItemEnchantments.Mutable mutableEnchants = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
		mutableEnchants.set(expDuplicator, 1);
		
		DataComponentPatch patch = DataComponentPatch.builder()
				.set(DataComponents.STORED_ENCHANTMENTS, mutableEnchants.toImmutable())
				.build();
		
		context.register(FARMER_1_EMERALD_STRAWBERRY, VillagerTrade.builder(
				new TradeCost(Items.EMERALD, 1),
				new ItemStackTemplate(ModItems.STRAWBERRY),
				64, 300, 5
		).build());
		
		context.register(FARMER_1_DIAMOND_STRAWBERRY_SEEDS, VillagerTrade.builder(
				new TradeCost(Items.DIAMOND, 1),
				new ItemStackTemplate(ModItems.STRAWBERRY_SEEDS, 32),
				64, 300, 5
		).build());
		
		context.register(FARMER_2_EMERALD_HONEY_BERRIES, VillagerTrade.builder(
				new TradeCost(Items.EMERALD, 1),
				new ItemStackTemplate(ModItems.HONEY_BERRIES, 32),
				64, 300, 5
		).build());
		
		context.register(MASON_1_FLUORITE_CHISEL, VillagerTrade.builder(
				new TradeCost(ModItems.FLUORITE, 1),
				new ItemStackTemplate(ModItems.CHISEL, 1),
				64, 300, 5
		).build());
		
		context.register(LIBRARIAN_1_FLUORITE_ENCHANTED_BOOK, VillagerTrade.builder(
				new TradeCost(ModItems.FLUORITE, 1),
				new ItemStackTemplate(enchantedBook, 2, patch),
				64, 300, 5
		).build());
		
		context.register(FARMER_1_EMERALD_STRAWBERRY_SEEDS, VillagerTrade.builder(
				new TradeCost(Items.EMERALD, 1),
				new ItemStackTemplate(ModItems.STRAWBERRY_SEEDS, 16),
				64, 300, 5
		).build());
		
		context.register(TOOLSMITH_1_IRON_FLUORITE, VillagerTrade.builder(
				new TradeCost(Items.IRON_INGOT, 1),
				new ItemStackTemplate(ModItems.FLUORITE, 64),
				64, 300, 5
		).build());
		
		context.register(ARMORER_3_DIAMOND_FLUORITE_CHEST_PLATE, VillagerTrade.builder(
				new TradeCost(Items.DIAMOND, 1),
				new ItemStackTemplate(ModItems.FLUORITE_CHESTPLATE, 1),
				64, 300, 5
		).build());
		
		context.register(WEAPONSMITH_2_BOW_KAUPEN_BOW, VillagerTrade.builder(
				new TradeCost(Items.BOW, 1),
				new ItemStackTemplate(ModItems.KAUPEN_BOW, 1),
				64, 300, 5
		).build());
		
		context.register(WEAPONSMITH_3_ECHO_SHARD_SCULKBEAM_STAFF, VillagerTrade.builder(
				new TradeCost(Items.ECHO_SHARD, 1),
				new ItemStackTemplate(ModItems.SCULKBEAM_STAFF, 1),
				64, 300, 5
		).build());
		
		context.register(WEAPONSMITH_3_SOUL_SAND_SPECTRE_STAFF, VillagerTrade.builder(
				new TradeCost(Items.SOUL_SAND, 1),
				new ItemStackTemplate(ModItems.SPECTRE_STAFF, 1),
				64, 300, 5
		).build());
	}
	
	private static ResourceKey<VillagerTrade> createKey(String name) {
		return ResourceKey.create(Registries.VILLAGER_TRADE, TutorialMod.id(name));
	}
	
	private static Holder<ContextIntProvider> intExact(int value) {
		return ContextIntProviders.exactly(value);
	}
	
	private static Holder<ContextFloatProvider> floatExact(float value) {
		return ContextFloatProviders.exactly(value);
	}
}
