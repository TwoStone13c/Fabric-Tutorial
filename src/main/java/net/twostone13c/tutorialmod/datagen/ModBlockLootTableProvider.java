package net.twostone13c.tutorialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.block.custom.HoneyBerryBushBlock;
import net.twostone13c.tutorialmod.block.custom.RiceCropBlock;
import net.twostone13c.tutorialmod.block.custom.StrawberryCropBlock;
import net.twostone13c.tutorialmod.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootTableProvider {
	private final CompletableFuture<HolderLookup.Provider> registriesFuture;
	
	public ModBlockLootTableProvider(FabricDataOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(packOutput, registriesFuture);
		this.registriesFuture = registriesFuture;
	}

	@Override
	public void generate() {
		dropSelf(ModBlocks.FLUORITE_BLOCK);
		dropSelf(ModBlocks.FLUORITE_STAIRS);
		add(ModBlocks.FLUORITE_SLAB, this::createSlabItemTable);
		dropSelf(ModBlocks.FLUORITE_FENCE);
		dropSelf(ModBlocks.FLUORITE_FENCE_GATE);
		dropSelf(ModBlocks.FLUORITE_WALL);
		dropSelf(ModBlocks.FLUORITE_PRESSURE_PLATE);
		dropSelf(ModBlocks.FLUORITE_BUTTON);
		add(ModBlocks.FLUORITE_DOOR, this::createDoorTable);
		dropSelf(ModBlocks.FLUORITE_TRAPDOOR);
		dropSelf(ModBlocks.RAW_FLUORITE_BLOCK);
		dropSelf(ModBlocks.FLUORITE_BRICKS);
		dropSelf(ModBlocks.MAGIC_BLOCK);
		dropSelf(ModBlocks.FLUORITE_LAMP);
		dropSelf(ModBlocks.PEDESTAL_BLOCK);

		add(ModBlocks.FLUORITE_ORE, createOreDrop(ModBlocks.FLUORITE_ORE, ModItems.RAW_FLUORITE));
		add(ModBlocks.FLUORITE_DEEPSLATE_ORE, createOreDrop(ModBlocks.FLUORITE_DEEPSLATE_ORE, ModItems.RAW_FLUORITE));
		add(ModBlocks.FLUORITE_END_ORE, this.createOreDrops(ModBlocks.FLUORITE_END_ORE, ModItems.RAW_FLUORITE, 6, 10));
		add(ModBlocks.FLUORITE_NETHER_ORE, this.createOreDrops(ModBlocks.FLUORITE_NETHER_ORE, ModItems.RAW_FLUORITE, 3, 7));
		
		this.add(ModBlocks.STRAWBERRY_CROP, this.createCropDrops(ModBlocks.STRAWBERRY_CROP, ModItems.STRAWBERRY, ModItems.STRAWBERRY_SEEDS,
				LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.STRAWBERRY_CROP)
						.setProperties(StatePropertiesPredicate.Builder.properties()
								.hasProperty(StrawberryCropBlock.AGE, StrawberryCropBlock.MAX_AGE))));

		this.add(ModBlocks.RICE_CROP, this.createCropDrops(ModBlocks.RICE_CROP, ModItems.RICE_SHOOT, ModItems.RICE_SHOOT,
				LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.RICE_CROP)
						.setProperties(StatePropertiesPredicate.Builder.properties()
								.hasProperty(RiceCropBlock.AGE, RiceCropBlock.MAX_AGE))));

		this.add(
				ModBlocks.HONEY_BERRY_BUSH,
				block -> this.applyExplosionDecay(
						block,
						LootTable.lootTable()
								.withPool(
										LootPool.lootPool()
												.when(
														LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.HONEY_BERRY_BUSH).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(HoneyBerryBushBlock.AGE, 3))
												)
												.add(LootItem.lootTableItem(ModItems.HONEY_BERRIES))
												.apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 3)))
												.apply(ApplyBonusCount.addUniformBonusCount(fortune()))
								)
								.withPool(
										LootPool.lootPool()
												.when(
														LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.HONEY_BERRY_BUSH).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(HoneyBerryBushBlock.AGE, 2))
												)
												.add(LootItem.lootTableItem(ModItems.HONEY_BERRIES))
												.apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2)))
												.apply(ApplyBonusCount.addUniformBonusCount(fortune()))
								)
				)
		);
	}

	public LootTable.Builder createOreDrops(final Block block, ItemLike dropItem, int minCount, int maxCount) {
		return this.createSilkTouchDispatchTable(
				block,
				this.applyExplosionDecay(
						block,
						LootItem.lootTableItem(dropItem)
								.apply(SetItemCountFunction.setCount(UniformGenerator.between(minCount, maxCount)))
								.apply(ApplyBonusCount.addOreBonusCount(fortune()))
				)
		);
	}
	
	private Holder<Enchantment> fortune() {
		return registriesFuture.join().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE);
	}
}
