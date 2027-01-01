package net.twostone13c.tutorialmod.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

import java.util.List;

public class KaupenBowItem extends BowItem {
	// Lower number = faster draw speed (vanilla is 20.0F ticks = 1 second)
	public static final float DRAW_TICKS_FOR_MAX_POWER = 1.0F;
	public static final float VELOCITY_MULTIPLIER = 5.0F; // Vanilla is 3.0F
	public static final double BASE_DAMAGE =500000.0;         // Vanilla is 2.0
	
	public static final int FIRE_SECONDS = 60;
	public static final float BONUS_FIRE_DAMAGE = 1000.0F;
	
	public static final int FULL_CHARGE_BONUS_KNOCKBACK = 2;
	
	public KaupenBowItem(Properties properties) {
		super(properties);
	}
	
	// Allow drawing the bow even when you have 0 arrows in your inventory
	@Override
	public @NonNull InteractionResultHolder<ItemStack> use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
		player.startUsingItem(hand);
		return InteractionResultHolder.consume(player.getItemInHand(hand));
	}

	@Override
	public void releaseUsing(@NonNull ItemStack stack, @NonNull Level level, @NonNull LivingEntity entity, int timeLeft) {
		if (!(entity instanceof Player player)) {
			return;
		}
		
		ItemStack projectileStack = player.getProjectile(stack);
		// If no arrow is found in inventory, default to a normal arrow; otherwise copy it so it's never consumed
		ItemStack arrowToShoot = projectileStack.isEmpty()
				? new ItemStack(Items.ARROW)
				: projectileStack.copy();
		arrowToShoot.setCount(1);
		
		int useDuration = this.getUseDuration(stack, entity) - timeLeft;
		float power = getCustomPowerForTime(useDuration);
		if (power < 0.1F) {
			return;
		}
		
		if (level instanceof ServerLevel serverLevel) {
			ArrowItem arrowItem = arrowToShoot.getItem() instanceof ArrowItem item ? item : (ArrowItem) Items.ARROW;
			AbstractArrow arrow = arrowItem.createArrow(serverLevel, arrowToShoot, player, stack);
			arrow.setBaseDamage(BASE_DAMAGE);
			arrow.setNoGravity(true);
			arrow.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
			arrow.setRemainingFireTicks(FIRE_SECONDS * 20);
			arrow.setCritArrow(power >= 1.0F);
			arrow.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F,
					power * VELOCITY_MULTIPLIER, 0.0F);
			if (arrow.isCritArrow()) {
				arrow.setDeltaMovement(arrow.getDeltaMovement().scale(1.0 + FULL_CHARGE_BONUS_KNOCKBACK * 0.1));
			}
			serverLevel.addFreshEntity(arrow);
			if (arrow.isCritArrow()) {
				serverLevel.sendParticles(ParticleTypes.CRIT, arrow.getX(), arrow.getY(), arrow.getZ(),
						18, 0.25, 0.25, 0.25, 0.15);
			}
		}
		
		level.playSound(
				null,
				player.getX(),
				player.getY(),
				player.getZ(),
				SoundEvents.ARROW_SHOOT,
				SoundSource.PLAYERS,
				1.0F,
				1.0F / (level.getRandom().nextFloat() * 0.4F + 1.2F) + power * 0.5F
		);
		player.awardStat(Stats.ITEM_USED.get(this));
	}
	
	private static float getCustomPowerForTime(int chargeTicks) {
		float power = chargeTicks / DRAW_TICKS_FOR_MAX_POWER;
		power = (power * power + power * 2.0F) / 3.0F;
		return Math.min(power, 1.0F);
	}
	
	@Override
	public void inventoryTick(@NonNull ItemStack itemStack, @NonNull Level level, @NonNull Entity owner,
							  int slotId, boolean isSelected) {
		if (owner instanceof Player player) {
			player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 40, 255, false, false, true));
			player.addEffect(new MobEffectInstance(MobEffects.SATURATION, 40, 255, false, false, true));
			player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 255, false, false, true));
			player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 255, false, false, true));
			player.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 40, 255, false, false, true));
			player.addEffect(new MobEffectInstance(MobEffects.LUCK, 40, 255, false, false, true));
			player.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 40, 255, false, false, true));
		}
		
		super.inventoryTick(itemStack, level, owner, slotId, isSelected);
	}
	
	@Override
	public void appendHoverText(
			@NonNull ItemStack stack,
			Item.TooltipContext context,
			@NonNull List<Component> tooltip,
			@NonNull TooltipFlag flag
	) {
		tooltip.add(Component.translatable("tooltip.tutorialmod.kaupen_bow.line1").withStyle(ChatFormatting.GOLD));
		tooltip.add(Component.translatable("tooltip.tutorialmod.kaupen_bow.line2").withStyle(ChatFormatting.GRAY));
		super.appendHoverText(stack, context, tooltip, flag);
	}
}