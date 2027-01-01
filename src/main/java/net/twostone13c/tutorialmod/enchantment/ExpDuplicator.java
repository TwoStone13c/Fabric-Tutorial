package net.twostone13c.tutorialmod.enchantment;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.jspecify.annotations.Nullable;

public final class ExpDuplicator {
	private static final int EXPERIENCE_MULTIPLIER = 1_000_000;
	private static final ThreadLocal<MiningContext> MINING_CONTEXT = new ThreadLocal<>();
	
	private ExpDuplicator() {
	}
	
	public static boolean grantMobExperience(ServerLevel level, @Nullable Entity source, int experience) {
		Player player = getPlayer(source);
		return player != null && grantExperience(level, player, player.getMainHandItem(), experience);
	}
	
	public static boolean grantMiningExperience(ServerLevel level, int experience) {
		MiningContext context = MINING_CONTEXT.get();
		if (context == null || context.player().level() != level) {
			return false;
		}
		
		return grantExperience(level, context.player(), context.tool(), experience);
	}
	
	public static void beginMiningContext(Player player, ItemStack tool) {
		MINING_CONTEXT.set(new MiningContext(player, tool));
	}
	
	public static void endMiningContext() {
		MINING_CONTEXT.remove();
	}

	public static void withMiningContext(@Nullable Player player, ItemStack tool, Runnable action) {
		MiningContext previous = MINING_CONTEXT.get();
		if (player == null) {
			MINING_CONTEXT.remove();
		} else {
			MINING_CONTEXT.set(new MiningContext(player, tool));
		}
		try {
			action.run();
		} finally {
			if (previous == null) {
				MINING_CONTEXT.remove();
			} else {
				MINING_CONTEXT.set(previous);
			}
		}
	}
	
	private static boolean grantExperience(ServerLevel level, Player player, ItemStack tool, int experience) {
		if (experience <= 0 || player == null) {
			return false;
		}
		
		Holder<Enchantment> enchantment = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
				.getOrThrow(ModEnchantments.EXP_DUPLICATOR);
		int enchantmentLevel = EnchantmentHelper.getItemEnchantmentLevel(enchantment, tool);
		if (enchantmentLevel <= 0) {
			return false;
		}
		
		long multiplier = (long) EXPERIENCE_MULTIPLIER * enchantmentLevel;
		int multipliedExperience = experience > Integer.MAX_VALUE / multiplier
				? Integer.MAX_VALUE : (int) (experience * multiplier);
		player.giveExperiencePoints(multipliedExperience);
		return true;
	}
	
	private static @Nullable Player getPlayer(@Nullable Entity source) {
		if (source instanceof Player player) {
			return player;
		}
		
		return source instanceof Projectile projectile && projectile.getOwner() instanceof Player player ? player : null;
	}
	
	private record MiningContext(Player player, ItemStack tool) {
	}
}