package net.twostone13c.tutorialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelTemplates;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.block.custom.HoneyBerryBushBlock;
import net.twostone13c.tutorialmod.block.custom.RiceCropBlock;
import net.twostone13c.tutorialmod.block.custom.StrawberryCropBlock;
import net.twostone13c.tutorialmod.item.ModItems;

public class ModModelProvider extends FabricModelProvider {
	public ModModelProvider(FabricDataOutput output) {
		super(output);
	}

	@Override
	public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
		blockModelGenerators.family(ModBlocks.FLUORITE_BLOCK)
				.stairs(ModBlocks.FLUORITE_STAIRS)
				.slab(ModBlocks.FLUORITE_SLAB)
				.button(ModBlocks.FLUORITE_BUTTON)
				.pressurePlate(ModBlocks.FLUORITE_PRESSURE_PLATE)
				.fence(ModBlocks.FLUORITE_FENCE)
				.fenceGate(ModBlocks.FLUORITE_FENCE_GATE)
				.wall(ModBlocks.FLUORITE_WALL);

		blockModelGenerators.createDoor(ModBlocks.FLUORITE_DOOR);
		blockModelGenerators.createTrapdoor(ModBlocks.FLUORITE_TRAPDOOR);
		blockModelGenerators.createTrivialCube(ModBlocks.RAW_FLUORITE_BLOCK);
		blockModelGenerators.createTrivialCube(ModBlocks.FLUORITE_ORE);
		blockModelGenerators.createTrivialCube(ModBlocks.FLUORITE_END_ORE);
		blockModelGenerators.createTrivialCube(ModBlocks.FLUORITE_NETHER_ORE);
		blockModelGenerators.createTrivialCube(ModBlocks.FLUORITE_DEEPSLATE_ORE);
		blockModelGenerators.createTrivialCube(ModBlocks.FLUORITE_BRICKS);
		blockModelGenerators.createTrivialCube(ModBlocks.MAGIC_BLOCK);
		blockModelGenerators.createNonTemplateModelBlock(ModBlocks.PEDESTAL_BLOCK);
		blockModelGenerators.createCropBlock(ModBlocks.STRAWBERRY_CROP, StrawberryCropBlock.AGE, 0, 1, 2, 3, 4, 5);
		blockModelGenerators.createCropBlock(ModBlocks.RICE_CROP, RiceCropBlock.AGE, 0, 1, 2, 3, 4, 5, 6, 7);
		blockModelGenerators.createCropBlock(ModBlocks.HONEY_BERRY_BUSH, HoneyBerryBushBlock.AGE, 0, 1, 2, 3);
	}

	@Override
	public void generateItemModels(ItemModelGenerators itemModelGenerators) {
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.RAW_FLUORITE, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.STRAWBERRY, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.COMBUSTIBLE_SPORES, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.OBSIDIAN_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.BEDROCK_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_SPEAR, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_HELMET, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_CHESTPLATE, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_LEGGINGS, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_BOOTS, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_HORSE_ARMOR, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.BAR_BRAWL_MUSIC_DISC, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.SPECTRE_STAFF, ModelTemplates.FLAT_HANDHELD_ITEM);
	}
}
