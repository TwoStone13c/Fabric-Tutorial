package net.twostone13c.tutorialmod.effect;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.twostone13c.tutorialmod.TutorialMod;

public class ModEffects {
	public static final Holder<MobEffect> STINKY = registerMobEffect("stinky",
			new StinkyEffect(MobEffectCategory.NEUTRAL, 0xde601d));

	private static Holder<MobEffect> registerMobEffect(String name, MobEffect effect) {
		return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, name), effect);
	}

	public static void registerEffects() {
		TutorialMod.LOGGER.info("Registering effects for " + TutorialMod.MOD_ID);
	}
}
