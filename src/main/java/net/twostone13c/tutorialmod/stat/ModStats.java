package net.twostone13c.tutorialmod.stat;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.stats.Stat;
import net.minecraft.stats.StatFormatter;
import net.minecraft.stats.Stats;
import net.twostone13c.tutorialmod.TutorialMod;

public class ModStats {
	public static final Stat<?> CHISEL_USED_STAT = makeCustomStat("chisel_used");
	
	private static Stat<?> makeCustomStat(String key) {
		ResourceLocation identifier = ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, key);
		ResourceLocation newStat = Registry.register(BuiltInRegistries.CUSTOM_STAT, key, identifier);
		
		return Stats.CUSTOM.get(newStat, StatFormatter.DEFAULT);
	}
	
	public static void registerStats() {
		TutorialMod.LOGGER.info("Registering Stats for " + TutorialMod.MOD_ID);
	}
}
