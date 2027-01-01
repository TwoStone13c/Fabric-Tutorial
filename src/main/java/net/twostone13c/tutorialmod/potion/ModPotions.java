package net.twostone13c.tutorialmod.potion;

import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.twostone13c.tutorialmod.TutorialMod;
import net.twostone13c.tutorialmod.effect.ModEffects;

public class ModPotions {
	public static final Holder<Potion> STINKY_POTION = registerPotion("stinky_potion",
			new Potion("stinky_potion",
					new MobEffectInstance(
							ModEffects.STINKY, 1200, 0)));
	
	private static Holder<Potion> registerPotion(String name, Potion potion) {
		return Registry.registerForHolder(BuiltInRegistries.POTION,
				ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, name), potion);
	}
	
	public static void registerPotions() {
		FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
			builder.registerPotionRecipe(Potions.AWKWARD, Ingredient.of(Items.DIRT), STINKY_POTION);
			builder.registerItemRecipe(Items.POTION, Ingredient.of(Items.GUNPOWDER), Items.SPLASH_POTION);
			builder.registerItemRecipe(Items.SPLASH_POTION, Ingredient.of(Items.DRAGON_BREATH), Items.LINGERING_POTION);
		});
		TutorialMod.LOGGER.info("Registering Potions for " + TutorialMod.MOD_ID);
	}
}
