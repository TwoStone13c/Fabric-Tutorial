package net.twostone13c.tutorialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.provider.FabricBrewingProvider;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.twostone13c.tutorialmod.potion.ModPotions;

public class ModBrewingProvider extends FabricBrewingProvider {
	public ModBrewingProvider(RecipeOutput output) {
		super(output);
	}
	
	@Override
	protected void buildMixes() {
		buildMix(Potions.AWKWARD, Items.DIRT, ModPotions.STINKY_POTION);
	}
}
