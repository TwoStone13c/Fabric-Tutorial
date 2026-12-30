package net.twostone13c.tutorialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.*;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.predicates.LocationPredicate;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.advancements.triggers.ItemUsedOnLocationTrigger;
import net.minecraft.core.ClientAsset;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStackTemplate;
import net.twostone13c.tutorialmod.TutorialMod;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.item.ModItems;
import org.jspecify.annotations.NonNull;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementsProvider extends FabricAdvancementProvider {
	public ModAdvancementsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
		super(output, registryLookup);
	}
	
	@Override
	public void generateAdvancement(HolderLookup.Provider registryLookup, @NonNull Consumer<AdvancementHolder> consumer) {
		var blocks = registryLookup.lookupOrThrow(Registries.BLOCK);
		var items = registryLookup.lookupOrThrow(Registries.ITEM);
		
		AdvancementHolder root = Advancement.Builder.advancement()
				.display(
						new DisplayInfo(
								new ItemStackTemplate(ModItems.FLUORITE), // or ModItems.FLUORITE.getDefaultInstance()
								Component.translatable("advancements.tutorialmod.root.title"),
								Component.translatable("advancements.tutorialmod.root.description"),
								Optional.of(new ClientAsset.ResourceTexture(
										Identifier.withDefaultNamespace("gui/advancements/backgrounds/adventure")
								)),
								AdvancementType.TASK,
								false, // showToast
								true,  // announceChat
								false  // hidden
						)
				)
				.addCriterion("has_fluorite", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.FLUORITE))
				.save(consumer, Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, "tutorialmod/root"));
		
		AdvancementHolder plantSeed = Advancement.Builder.advancement()
				.parent(root)
				.display(
						ModItems.RICE_SHOOT,
						Component.translatable("advancements.tutorialmod.plant_custom.title"),
						Component.translatable("advancements.tutorialmod.plant_custom.description"),
						AdvancementType.TASK,
						true,
						true,
						false
				)
				.requirements(AdvancementRequirements.Strategy.OR)
				.addCriterion("berries", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.HONEY_BERRY_BUSH))
				.addCriterion("rice", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.RICE_CROP))
				.addCriterion("strawberry", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.STRAWBERRY_CROP))
				.save(consumer, Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, "tutorialmod/plant_custom"));
		
		AdvancementHolder useChisel = Advancement.Builder.advancement()
				.parent(root)
				.display(
						ModItems.CHISEL,
						Component.translatable("advancements.tutorialmod.chisel_stone.title"),
						Component.translatable("advancements.tutorialmod.chisel_stone.description"),
						AdvancementType.TASK,
						true,
						true,
						false
				)
				.addCriterion("chisel_stone", ItemUsedOnLocationTrigger.TriggerInstance.itemUsedOnBlock(LocationPredicate.Builder.location(),
						ItemPredicate.Builder.item().of(items, ModItems.CHISEL.asItem())))
				.save(consumer, Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, "tutorialmod/chisel_stone"));
	}
}
