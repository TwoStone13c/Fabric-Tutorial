package net.twostone13c.tutorialmod.effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownPotion;
import org.jspecify.annotations.Nullable;

import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

public final class StinkyAttribution {
	private static final Map<LivingEntity, UUID> APPLIERS = Collections.synchronizedMap(new WeakHashMap<>());
	
	private StinkyAttribution() {
	}
	
	public static void capture(LivingEntity entity, @Nullable Entity source) {
		Player player = source instanceof Player directPlayer ? directPlayer
				: source instanceof ThrownPotion potion && potion.getOwner() instanceof Player owner ? owner : null;
		
		if (player == null) {
			APPLIERS.remove(entity);
		} else {
			APPLIERS.put(entity, player.getUUID());
		}
	}
	
	public static @Nullable ServerPlayer getApplier(ServerLevel level, LivingEntity entity) {
		UUID uuid = APPLIERS.get(entity);
		return uuid == null ? null : level.getServer().getPlayerList().getPlayer(uuid);
	}
}