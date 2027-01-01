package net.twostone13c.tutorialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.item.ModItems;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
	public ModRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	public void buildRecipes(RecipeOutput output) {
		RecipeOutput delegate = output;
		output = new RecipeOutput() {
			@Override
			public void accept(ResourceLocation recipeId, Recipe<?> recipe, @Nullable AdvancementHolder advancement) {
				delegate.accept(recipeId, recipe, withoutRecipeUnlockCriterion(advancement));
			}

			@Override
			public Advancement.Builder advancement() {
				return delegate.advancement();
			}
		};

				List<ItemLike> FLUORITE_SMELTABLES = List.of(
						ModItems.RAW_FLUORITE, ModBlocks.FLUORITE_ORE,
						ModBlocks.FLUORITE_DEEPSLATE_ORE, ModBlocks.FLUORITE_END_ORE,
						ModBlocks.FLUORITE_NETHER_ORE
				);
		
		RecipeProvider.oreSmelting(output,
				FLUORITE_SMELTABLES, RecipeCategory.MISC,
						ModItems.FLUORITE, 5, 150, "fluorite"
				);
		RecipeProvider.oreBlasting(output,
				FLUORITE_SMELTABLES, RecipeCategory.MISC,
						ModItems.FLUORITE, 2.5f, 75, "fluorite"
				);
		
		RecipeProvider.nineBlockStorageRecipes(output,
						RecipeCategory.MISC, ModItems.FLUORITE, RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORITE_BLOCK
				);
		RecipeProvider.nineBlockStorageRecipes(output,
						RecipeCategory.MISC, ModItems.RAW_FLUORITE, RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_FLUORITE_BLOCK
				);
		
		ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.FLUORITE, 4)
						.requires(ModItems.FLUORITE)
						.requires(Items.STICK)
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.group("fluorite")
						.save(output, "fluorite_quadrupler");
		
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.CHISEL)
						.pattern("F")
						.pattern("I")
						.pattern("S")
						.define('F', ModItems.FLUORITE)
						.define('I', Items.IRON_INGOT)
						.define('S', Items.STICK)
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.group("fluorite")
						.save(output);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORITE_BRICKS, 4)
						.pattern("FF")
						.pattern("FF")
						.define('F', ModBlocks.FLUORITE_BLOCK)
						.unlockedBy(getHasName(ModBlocks.FLUORITE_BLOCK), has(ModBlocks.FLUORITE_BLOCK))
						.save(output);
		
		RecipeProvider.stonecutterResultFromBase(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORITE_BRICKS, ModBlocks.FLUORITE_BLOCK);

				stairBuilder(ModBlocks.FLUORITE_STAIRS, Ingredient.of(ModBlocks.FLUORITE_BLOCK))
						.unlockedBy(getHasName(ModBlocks.FLUORITE_BLOCK), has(ModBlocks.FLUORITE_BLOCK))
						.group("fluorite")
						.save(output);
		
		RecipeProvider.slab(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORITE_SLAB, ModBlocks.FLUORITE_BLOCK);

				buttonBuilder(ModBlocks.FLUORITE_BUTTON, Ingredient.of(ModItems.FLUORITE))
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.group("fluorite")
						.save(output);
		
		RecipeProvider.pressurePlate(output, ModBlocks.FLUORITE_PRESSURE_PLATE, ModItems.FLUORITE);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.OBSIDIAN_PICKAXE)
						.pattern("OOO")
						.pattern(" S ")
						.pattern(" S ")
						.define('O', Items.OBSIDIAN)
						.define('S', Items.STICK)
						.unlockedBy(getHasName(Items.OBSIDIAN), has(Items.OBSIDIAN))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.save(output);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.BEDROCK_PICKAXE)
						.pattern("BBB")
						.pattern(" S ")
						.pattern(" S ")
						.define('B', Items.BEDROCK)
						.define('S', Items.STICK)
						.unlockedBy(getHasName(Items.BEDROCK), has(Items.BEDROCK))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.save(output);
		
		RecipeProvider.stonecutterResultFromBase(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORITE_STAIRS, ModBlocks.FLUORITE_BLOCK);
		RecipeProvider.stonecutterResultFromBase(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORITE_SLAB, ModBlocks.FLUORITE_BLOCK);

				fenceBuilder(ModBlocks.FLUORITE_FENCE, Ingredient.of(ModItems.FLUORITE))
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.group("fluorite")
						.save(output);

				fenceGateBuilder(ModBlocks.FLUORITE_FENCE_GATE, Ingredient.of(ModItems.FLUORITE))
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.group("fluorite")
						.save(output);
		
		RecipeProvider.wall(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORITE_WALL, ModBlocks.FLUORITE_BLOCK);

				doorBuilder(ModBlocks.FLUORITE_DOOR, Ingredient.of(ModItems.FLUORITE))
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.group("fluorite")
						.save(output);
				trapdoorBuilder(ModBlocks.FLUORITE_TRAPDOOR, Ingredient.of(ModItems.FLUORITE))
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.group("fluorite")
						.save(output);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.FLUORITE_SWORD)
						.pattern("F")
						.pattern("F")
						.pattern("S")
						.define('F', ModItems.FLUORITE)
						.define('S', Items.STICK)
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.group("fluorite")
						.save(output);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_PICKAXE)
						.pattern("FFF")
						.pattern(" S ")
						.pattern(" S ")
						.define('F', ModItems.FLUORITE)
						.define('S', Items.STICK)
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.group("fluorite")
						.save(output);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_SHOVEL)
						.pattern("F")
						.pattern("S")
						.pattern("S")
						.define('F', ModItems.FLUORITE)
						.define('S', Items.STICK)
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.group("fluorite")
						.save(output);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_AXE)
						.pattern("FF")
						.pattern("SF")
						.pattern("S ")
						.define('F', ModItems.FLUORITE)
						.define('S', Items.STICK)
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.group("fluorite")
						.save(output);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.FLUORITE_HOE)
						.pattern("FF")
						.pattern("S ")
						.pattern("S ")
						.define('F', ModItems.FLUORITE)
						.define('S', Items.STICK)
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.group("fluorite")
						.save(output);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.FLUORITE_SPEAR)
						.pattern("  F")
						.pattern(" S ")
						.pattern("S  ")
						.define('F', ModItems.FLUORITE)
						.define('S', Items.STICK)
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.group("fluorite")
						.save(output);
		
		
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.FLUORITE_HELMET)
						.pattern("FFF")
						.pattern("F F")
						.define('F', ModItems.FLUORITE)
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.group("fluorite")
						.save(output);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.FLUORITE_CHESTPLATE)
						.pattern("F F")
						.pattern("FFF")
						.pattern("FFF")
						.define('F', ModItems.FLUORITE)
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.group("fluorite")
						.save(output);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.FLUORITE_LEGGINGS)
						.pattern("FFF")
						.pattern("F F")
						.pattern("F F")
						.define('F', ModItems.FLUORITE)
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.group("fluorite")
						.save(output);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.FLUORITE_BOOTS)
						.pattern("F F")
						.pattern("F F")
						.define('F', ModItems.FLUORITE)
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.group("fluorite")
						.save(output);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.KAUPEN_BOW)
						.pattern("F")
						.pattern("B")
						.pattern("F")
						.define('F', ModItems.FLUORITE)
						.define('B', Items.BOW)
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.unlockedBy(getHasName(Items.BOW), has(Items.BOW))
						.save(output);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.SCULKBEAM_STAFF)
						.pattern(" E ")
						.pattern("ESE")
						.pattern(" S ")
						.define('E', Items.ECHO_SHARD)
						.define('S', Items.STICK)
						.unlockedBy(getHasName(Items.ECHO_SHARD), has(Items.ECHO_SHARD))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.save(output);
		
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.SPECTRE_STAFF)
						.pattern("O")
						.pattern("S")
						.pattern("S")
						.define('O', Items.SOUL_SAND)
						.define('S', Items.STICK)
						.unlockedBy(getHasName(Items.SOUL_SAND), has(Items.SOUL_SAND))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.save(output);
		
	}
	
	private static @Nullable AdvancementHolder withoutRecipeUnlockCriterion(@Nullable AdvancementHolder holder) {
		if (holder == null || !holder.value().criteria().containsKey("has_the_recipe")) {
			return holder;
		}
		
		Advancement original = holder.value();
		var criteria = new LinkedHashMap<>(original.criteria());
		criteria.remove("has_the_recipe");
		if (criteria.isEmpty()) {
			return null;
		}
		
		List<List<String>> requirements = new ArrayList<>();
		for (List<String> requirement : original.requirements().requirements()) {
			List<String> remaining = requirement.stream().filter(name -> !name.equals("has_the_recipe")).toList();
			if (!remaining.isEmpty()) {
				requirements.add(remaining);
			}
		}
		
		Advancement fixed = new Advancement(original.parent(), original.display(), original.rewards(), criteria,
				new AdvancementRequirements(requirements), original.sendsTelemetryEvent());
		return new AdvancementHolder(holder.id(), fixed);
	}
}