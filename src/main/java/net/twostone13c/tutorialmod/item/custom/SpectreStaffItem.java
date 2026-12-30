package net.twostone13c.tutorialmod.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;

import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

public class SpectreStaffItem extends Item {
	public static final String SPECTRE_VEX_TAG = "tutorialmod.spectre_staff_vex";
	private static final double SHOT_RANGE = 1000.0;
	private static final int SHOT_COOLDOWN = 0;
	private static final int SUMMON_COOLDOWN = 0;
	private static final int BLINK_COOLDOWN = 0;
	private static final int VEX_LIFETIME = 20 * 20;
	
	public SpectreStaffItem(Properties properties) {
		super(properties);
	}
	
	@Override
	public @NonNull InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
		if (level instanceof ServerLevel serverLevel) {
			useAbility(serverLevel, player, hand);
		}
		return InteractionResult.SUCCESS;
	}
	
	@Override
	public @NonNull InteractionResult useOn(UseOnContext context) {
		if (context.getLevel() instanceof ServerLevel serverLevel && context.getPlayer() != null) {
			useAbility(serverLevel, context.getPlayer(), context.getHand());
		}
		return InteractionResult.SUCCESS;
	}
	
	private static void useAbility(ServerLevel level, Player player, InteractionHand hand) {
		ItemStack staff = player.getItemInHand(hand);
		if (player.getCooldowns().isOnCooldown(staff)) {
			return;
		}
		
		if (player.isCrouching()) {
			summonVexes(level, player, staff);
		} else if (player.isSprinting()) {
			blink(level, player, staff);
		} else {
			fireSpectralShot(level, player, staff);
		}
	}
	
	private static void fireSpectralShot(ServerLevel level, Player player, ItemStack staff) {
		Vec3 start = player.getEyePosition();
		Vec3 direction = player.getLookAngle().normalize();
		Vec3 end = start.add(direction.scale(SHOT_RANGE));
		AABB searchBox = new AABB(start, end).inflate(1.0);
		
		LivingEntity target = null;
		Vec3 impact = end;
		double closestDistance = Double.MAX_VALUE;
		for (LivingEntity candidate : level.getEntitiesOfClass(LivingEntity.class, searchBox,
				entity -> entity != player && entity.isAlive() && !entity.isSpectator())) {
			var hit = candidate.getBoundingBox().inflate(0.5).clip(start, end);
			if (hit.isPresent()) {
				double distance = start.distanceToSqr(hit.get());
				if (distance < closestDistance) {
					closestDistance = distance;
					target = candidate;
					impact = hit.get();
				}
			}
		}
		
		int particleCount = Math.max(1, (int) Math.ceil(start.distanceTo(impact) * 2.0));
		for (int i = 0; i <= particleCount; i++) {
			Vec3 position = start.lerp(impact, (double) i / particleCount);
			level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, position.x, position.y, position.z,
					1, 0.015, 0.015, 0.015, 0.0);
		}
		level.playSound(null, player.getX(), player.getY(), player.getZ(),
				SoundEvents.EVOKER_CAST_SPELL, SoundSource.PLAYERS, 0.8F, 0.7F);
		
		if (target != null && target.hurtServer(level, level.damageSources().sonicBoom(player), 10000000000.0F)) {
			target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 100, 1));
			target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 0));
			target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 80, 0));
			player.heal(10000000000000.0F);
		}
		
		player.getCooldowns().addCooldown(staff, SHOT_COOLDOWN);
	}
	
	private static void summonVexes(ServerLevel level, Player player, ItemStack staff) {
		List<Monster> targets = level.getEntitiesOfClass(Monster.class,
				player.getBoundingBox().inflate(20.0, 12.0, 20.0),
				monster -> monster.isAlive() && !monster.isAlliedTo(player));
		targets.sort(Comparator.comparingDouble(player::distanceToSqr));
		
		Vec3 look = player.getLookAngle().normalize();
		Vec3 side = new Vec3(-look.z, 0.0, look.x).normalize();
		for (int i = 0; i < 2; i++) {
			Vex vex = (Vex) BuiltInRegistries.ENTITY_TYPE
					.getValue(Identifier.fromNamespaceAndPath("minecraft", "vex"))
					.create(level, EntitySpawnReason.MOB_SUMMONED);
			Vec3 spawn = player.position().add(look.scale(1.0)).add(side.scale(i == 0 ? -0.8 : 0.8)).add(0.0, 1.0, 0.0);
			vex.setPos(spawn.x, spawn.y, spawn.z);
			vex.setYRot(player.getYRot());
			vex.addTag(SPECTRE_VEX_TAG);
			vex.setLimitedLife(VEX_LIFETIME);
			if (!targets.isEmpty()) {
				vex.setTarget(targets.get(i % targets.size()));
			}
			level.addFreshEntity(vex);
			level.sendParticles(ParticleTypes.SOUL, spawn.x, spawn.y, spawn.z, 10, 0.35, 0.35, 0.35, 0.02);
		}
		
		level.playSound(null, player.getX(), player.getY(), player.getZ(),
				SoundEvents.EVOKER_CAST_SPELL, SoundSource.PLAYERS, 1.0F, 0.9F);
		player.getCooldowns().addCooldown(staff, SUMMON_COOLDOWN);
	}
	
	private static void blink(ServerLevel level, Player player, ItemStack staff) {
		Vec3 origin = player.position();
		Vec3 direction = player.getLookAngle().normalize();
		Vec3 destination = null;
		for (double distance = 6.0; distance >= 1.0; distance -= 0.5) {
			Vec3 candidate = origin.add(direction.scale(distance));
			AABB destinationBox = player.getBoundingBox().move(candidate.subtract(origin));
			if (level.noCollision(player, destinationBox)) {
				destination = candidate;
				break;
			}
		}
		
		if (destination != null) {
			player.teleportTo(destination.x, destination.y, destination.z);
			player.setDeltaMovement(Vec3.ZERO);
			player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 10, 4, false, false));
			player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 20, 0, false, false));
			level.sendParticles(ParticleTypes.LARGE_SMOKE, origin.x, origin.y + 1.0, origin.z,
					18, 0.35, 0.55, 0.35, 0.04);
			level.sendParticles(ParticleTypes.SOUL, destination.x, destination.y + 1.0, destination.z,
					18, 0.35, 0.55, 0.35, 0.04);
			level.playSound(null, destination.x, destination.y, destination.z,
					SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 0.8F, 1.2F);
		}
		player.getCooldowns().addCooldown(staff, BLINK_COOLDOWN);
	}
	
	@Override
	public void appendHoverText(@NonNull ItemStack stack, @NonNull TooltipContext context,
								@NonNull TooltipDisplay display, @NonNull Consumer<Component> tooltipAdder,
								@NonNull TooltipFlag flag) {
		tooltipAdder.accept(Component.translatable("tooltip.tutorialmod.spectre_staff.line1").withStyle(ChatFormatting.AQUA));
		tooltipAdder.accept(Component.translatable("tooltip.tutorialmod.spectre_staff.line2").withStyle(ChatFormatting.GRAY));
		super.appendHoverText(stack, context, display, tooltipAdder, flag);
	}
}