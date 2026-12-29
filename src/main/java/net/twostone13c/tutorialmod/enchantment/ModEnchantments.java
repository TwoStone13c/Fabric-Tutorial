package net.twostone13c.tutorialmod.enchantment;

import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Util;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.twostone13c.tutorialmod.TutorialMod;
import net.twostone13c.tutorialmod.tags.ModTags;

public final class ModEnchantments {
	public static final ResourceKey<Enchantment> EXP_DUPLICATOR = ResourceKey.create(Registries.ENCHANTMENT,
			Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, "exp_duplicator"));
	
	private ModEnchantments() {
	}
	
	public static void bootstrap(BootstrapContext<Enchantment> context) {
		HolderSet<Item> eligibleItems = context.lookup(Registries.ITEM)
				.getOrThrow(ModTags.Items.EXP_DUPLICATOR_ENCHANTABLE);
		Enchantment.EnchantmentDefinition definition = Enchantment.definition(eligibleItems, eligibleItems,
				5, 255, Enchantment.dynamicCost(5, 0), Enchantment.dynamicCost(20, 0), 2,
				EquipmentSlotGroup.MAINHAND);
		
		context.register(EXP_DUPLICATOR, new Enchantment(
				Component.translatable(Util.makeDescriptionId("enchantment", EXP_DUPLICATOR.identifier())),
				definition, HolderSet.empty(), DataComponentMap.EMPTY));
	}
}