package net.twostone13c.tutorialmod.potion;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.twostone13c.tutorialmod.TutorialMod;
import net.twostone13c.tutorialmod.effect.ModEffects;

public class ModPotions {
	public static final Holder<Potion> STINKY_POTION = registerPotion("stinky_potion",
			new Potion("stinky_potion",
					new MobEffectInstance(
							ModEffects.STINKY, 1200, 0)));
	
	private static Holder<Potion> registerPotion(String name, Potion potion) {
		return Registry.registerForHolder(BuiltInRegistries.POTION,
				Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, name), potion);
	}
	
	public static void registerPotions() {
		TutorialMod.LOGGER.info("Registering Potions for " + TutorialMod.MOD_ID);
	}
}
