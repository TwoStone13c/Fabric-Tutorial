package net.twostone13c.tutorialmod.item;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.twostone13c.tutorialmod.TutorialMod;
import net.twostone13c.tutorialmod.tags.ModTags;

import java.util.List;
import java.util.Map;

public class ModArmorMaterials {
	public static final Holder<ArmorMaterial> FLUORITE_ARMOR_MATERIAL = register();
	
	private static Holder<ArmorMaterial> register() {
		ResourceLocation id = ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, "fluorite");
		ArmorMaterial material = new ArmorMaterial(
				Map.of(
						ArmorItem.Type.HELMET, 5,
						ArmorItem.Type.CHESTPLATE, 10,
						ArmorItem.Type.LEGGINGS, 15,
						ArmorItem.Type.BOOTS, 5,
						ArmorItem.Type.BODY, 25),
				20,
				SoundEvents.ARMOR_EQUIP_CHAIN,
				() -> Ingredient.of(ModTags.Items.FLUORITE_REPAIR),
				List.of(new ArmorMaterial.Layer(id)),
				10,
				10);
		return Registry.registerForHolder(BuiltInRegistries.ARMOR_MATERIAL, id, material);
	}


}
