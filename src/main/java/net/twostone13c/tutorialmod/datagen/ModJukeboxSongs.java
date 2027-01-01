package net.twostone13c.tutorialmod.datagen;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.Util;
import net.minecraft.world.item.JukeboxSong;
import net.twostone13c.tutorialmod.TutorialMod;
import net.twostone13c.tutorialmod.sound.ModSounds;

public class ModJukeboxSongs {
	public static final ResourceKey<JukeboxSong> BAR_BRAWL_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
			ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, "bar_brawl"));

	public static void bootstrap(BootstrapContext<JukeboxSong> context) {
		register(context, BAR_BRAWL_KEY, ModSounds.BAR_BRAWL, 162, 15);
	}

	private static void register(BootstrapContext<JukeboxSong> context, ResourceKey<JukeboxSong> key,
								 Holder.Reference<SoundEvent> soundEvent, int lengthInSeconds, int comparatorOutput) {
		context.register(key, new JukeboxSong(soundEvent,
				Component.translatable(Util.makeDescriptionId("jukebox_song", key.location())),
				lengthInSeconds, comparatorOutput));
	}
}
