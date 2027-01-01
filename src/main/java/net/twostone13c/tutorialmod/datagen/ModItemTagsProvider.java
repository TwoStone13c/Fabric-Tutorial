package net.twostone13c.tutorialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.twostone13c.tutorialmod.item.ModItems;
import net.twostone13c.tutorialmod.tags.ModTags;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagProvider.ItemTagProvider {
	public ModItemTagsProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.@NonNull Provider registries) {
		getOrCreateTagBuilder(ModTags.Items.TRANSFORMABLE_ITEMS)
				.add(key(ModItems.FLUORITE))
				.add(key(Items.IRON_INGOT))
				.add(key(Items.COAL))
				.add(key(Items.BRICK));
		
		getOrCreateTagBuilder(ModTags.Items.OBSIDIAN_TOOL_MATERIALS)
				.add(key(Items.OBSIDIAN));
		
		getOrCreateTagBuilder(ModTags.Items.BEDROCK_TOOL_MATERIALS)
				.add(key(Items.OBSIDIAN));
		
		getOrCreateTagBuilder(ModTags.Items.FLUORITE_REPAIR)
				.add(key(ModItems.FLUORITE));
		
		getOrCreateTagBuilder(ModTags.Items.EXP_DUPLICATOR_ENCHANTABLE)
				.addTag(ItemTags.SWORDS)
				.addTag(ItemTags.AXES)
				.addTag(ItemTags.PICKAXES)
				.addTag(ItemTags.SHOVELS)
				.addTag(ItemTags.HOES)
				.addTag(ItemTags.BOW_ENCHANTABLE)
				.add(key(Items.CROSSBOW))
				.add(key(Items.TRIDENT))
				.add(key(Items.MACE))
				.add(key(Items.SHEARS))
				.add(key(ModItems.CHISEL))
				.add(key(ModItems.SCULKBEAM_STAFF))
				.add(key(ModItems.SPECTRE_STAFF));
		
		getOrCreateTagBuilder(ItemTags.SWORDS)
				.add(key(ModItems.FLUORITE_SWORD));
		
		getOrCreateTagBuilder(ItemTags.PICKAXES)
				.add(key(ModItems.OBSIDIAN_PICKAXE))
				.add(key(ModItems.BEDROCK_PICKAXE))
				.add(key(ModItems.FLUORITE_PICKAXE));
		
		getOrCreateTagBuilder(ItemTags.SHOVELS)
				.add(key(ModItems.FLUORITE_SHOVEL));
		
		getOrCreateTagBuilder(ItemTags.AXES)
				.add(key(ModItems.FLUORITE_AXE));
		
		getOrCreateTagBuilder(ItemTags.HOES)
				.add(key(ModItems.FLUORITE_HOE));
		
		
		getOrCreateTagBuilder(ItemTags.HEAD_ARMOR)
				.add(key(ModItems.FLUORITE_HELMET));
		
		getOrCreateTagBuilder(ItemTags.CHEST_ARMOR)
				.add(key(ModItems.FLUORITE_CHESTPLATE));
		
		getOrCreateTagBuilder(ItemTags.LEG_ARMOR)
				.add(key(ModItems.FLUORITE_LEGGINGS));
		
		getOrCreateTagBuilder(ItemTags.FOOT_ARMOR)
				.add(key(ModItems.FLUORITE_BOOTS));
		
		getOrCreateTagBuilder(ItemTags.BOW_ENCHANTABLE)
				.add(key(ModItems.KAUPEN_BOW));
		
		getOrCreateTagBuilder(ItemTags.CREEPER_DROP_MUSIC_DISCS)
				.add(key(ModItems.BAR_BRAWL_MUSIC_DISC));

	}

	private ResourceKey<Item> key(Item item) {
		return BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow();
	}
}
