package net.twostone13c.tutorialmod.effect;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.throwableitemprojectile.AbstractThrownPotion;
import net.twostone13c.tutorialmod.TutorialMod;
import org.jspecify.annotations.Nullable;

import java.util.UUID;

public final class StinkyAttribution {
	public static final AttachmentType<UUID> APPLIER = AttachmentRegistry.createPersistent(
			TutorialMod.id("stinky_applier"), Codec.STRING.xmap(UUID::fromString, UUID::toString));
	
	private StinkyAttribution() {
	}
	
	public static void capture(LivingEntity entity, @Nullable Entity source) {
		Player player = source instanceof Player directPlayer ? directPlayer
				: source instanceof AbstractThrownPotion potion && potion.getOwner() instanceof Player owner ? owner : null;
		
		entity.setAttached(APPLIER, player == null ? null : player.getUUID());
	}
	
	public static @Nullable ServerPlayer getApplier(ServerLevel level, LivingEntity entity) {
		UUID uuid = entity.getAttached(APPLIER);
		return uuid == null ? null : level.getServer().getPlayerList().getPlayer(uuid);
	}
}