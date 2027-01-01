package net.twostone13c.tutorialmod.sound;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.twostone13c.tutorialmod.TutorialMod;

public class ModSounds {
	public static final SoundEvent CHISEL_USE = registerSoundEvent("chisel_use");

	public static final Holder.Reference<SoundEvent> BAR_BRAWL = registerJukeboxSong("bar_brawl");

	private static Holder.Reference<SoundEvent> registerJukeboxSong(String name) {
		ResourceLocation id = ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, name);
		return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, id,
				SoundEvent.createVariableRangeEvent(id));
	}

	private static SoundEvent registerSoundEvent(String name) {
		ResourceLocation id = ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, name);
		return Registry.register(BuiltInRegistries.SOUND_EVENT,
				id,
				SoundEvent.createVariableRangeEvent(id));
	}

	public static void registerSounds() {
		TutorialMod.LOGGER.info("Registering sounds for " + TutorialMod.MOD_ID);
	}
}