package net.twostone13c.tutorialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.ItemUsedOnLocationTrigger;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.twostone13c.tutorialmod.TutorialMod;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.item.ModItems;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementsProvider extends FabricAdvancementProvider {
	public ModAdvancementsProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
		super(output, registryLookup);
	}

	@Override
	public void generateAdvancement(HolderLookup.Provider registryLookup, @NonNull Consumer<AdvancementHolder> consumer) {
		AdvancementHolder root = Advancement.Builder.advancement()
				.display(ModItems.FLUORITE,
						Component.translatable("advancements.tutorialmod.root.title"),
						Component.translatable("advancements.tutorialmod.root.description"),
						ResourceLocation.withDefaultNamespace("gui/advancements/backgrounds/adventure"),
						AdvancementType.TASK, false, true, false)
				.addCriterion("has_fluorite", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.FLUORITE))
				.save(consumer, TutorialMod.MOD_ID + ":tutorialmod/root");
		
		Advancement.Builder.advancement()
				.parent(root)
				.display(ModItems.RICE_SHOOT,
						Component.translatable("advancements.tutorialmod.plant_custom.title"),
						Component.translatable("advancements.tutorialmod.plant_custom.description"),
						null, AdvancementType.TASK, true, true, false)
				.requirements(AdvancementRequirements.Strategy.OR)
				.addCriterion("berries", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(ModBlocks.HONEY_BERRY_BUSH))
				.addCriterion("rice", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(ModBlocks.RICE_CROP))
				.addCriterion("strawberry", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(ModBlocks.STRAWBERRY_CROP))
				.save(consumer, TutorialMod.MOD_ID + ":tutorialmod/plant_custom");
		
		Advancement.Builder.advancement()
				.parent(root)
				.display(ModItems.CHISEL,
						Component.translatable("advancements.tutorialmod.chisel_stone.title"),
						Component.translatable("advancements.tutorialmod.chisel_stone.description"),
						null, AdvancementType.TASK, true, true, false)
				.addCriterion("chisel_stone", ItemUsedOnLocationTrigger.TriggerInstance.itemUsedOnBlock(
						LocationPredicate.Builder.location(), ItemPredicate.Builder.item().of(ModItems.CHISEL)))
				.save(consumer, TutorialMod.MOD_ID + ":tutorialmod/chisel_stone");
	}
}
