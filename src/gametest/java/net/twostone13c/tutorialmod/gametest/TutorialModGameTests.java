package net.twostone13c.tutorialmod.gametest;

import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.twostone13c.tutorialmod.TutorialMod;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.block.custom.FluoriteLampBlock;
import net.twostone13c.tutorialmod.block.custom.StrawberryCropBlock;
import net.twostone13c.tutorialmod.data.ModDataComponents;
import net.twostone13c.tutorialmod.effect.ModEffects;
import net.twostone13c.tutorialmod.enchantment.ExpDuplicator;
import net.twostone13c.tutorialmod.enchantment.ModEnchantments;
import net.twostone13c.tutorialmod.item.ModItems;
import net.twostone13c.tutorialmod.item.custom.KaupenBowItem;
import net.twostone13c.tutorialmod.item.custom.SculkbeamStaffItem;
import net.twostone13c.tutorialmod.item.custom.SpectreStaffItem;
import net.twostone13c.tutorialmod.potion.ModPotions;
import net.twostone13c.tutorialmod.stat.ModStats;
import net.twostone13c.tutorialmod.tags.ModTags;

import java.util.List;

public class TutorialModGameTests implements FabricGameTest {
	private static final Item[] MOD_ITEMS = {
			ModItems.FLUORITE, ModItems.RAW_FLUORITE, ModItems.CHISEL, ModItems.STRAWBERRY,
			ModItems.HONEY_BERRIES, ModItems.OBSIDIAN_PICKAXE, ModItems.BEDROCK_PICKAXE,
			ModItems.COMBUSTIBLE_SPORES, ModItems.FLUORITE_SWORD, ModItems.FLUORITE_PICKAXE,
			ModItems.FLUORITE_SHOVEL, ModItems.FLUORITE_AXE, ModItems.FLUORITE_HOE,
			ModItems.FLUORITE_SPEAR, ModItems.KAUPEN_BOW, ModItems.SCULKBEAM_STAFF,
			ModItems.SPECTRE_STAFF, ModItems.FLUORITE_HELMET, ModItems.FLUORITE_CHESTPLATE,
			ModItems.FLUORITE_LEGGINGS, ModItems.FLUORITE_BOOTS, ModItems.FLUORITE_HORSE_ARMOR,
			ModItems.STRAWBERRY_SEEDS, ModItems.RICE_SHOOT, ModItems.BAR_BRAWL_MUSIC_DISC
	};
	private static final Block[] MOD_BLOCKS = {
			ModBlocks.FLUORITE_BLOCK, ModBlocks.FLUORITE_STAIRS, ModBlocks.FLUORITE_SLAB,
			ModBlocks.FLUORITE_BUTTON, ModBlocks.FLUORITE_PRESSURE_PLATE, ModBlocks.FLUORITE_DOOR,
			ModBlocks.FLUORITE_TRAPDOOR, ModBlocks.FLUORITE_FENCE, ModBlocks.FLUORITE_FENCE_GATE,
			ModBlocks.FLUORITE_WALL, ModBlocks.RAW_FLUORITE_BLOCK, ModBlocks.FLUORITE_ORE,
			ModBlocks.FLUORITE_DEEPSLATE_ORE, ModBlocks.FLUORITE_NETHER_ORE,
			ModBlocks.FLUORITE_END_ORE, ModBlocks.FLUORITE_BRICKS, ModBlocks.MAGIC_BLOCK,
			ModBlocks.FLUORITE_LAMP, ModBlocks.PEDESTAL_BLOCK, ModBlocks.STRAWBERRY_CROP,
			ModBlocks.HONEY_BERRY_BUSH, ModBlocks.RICE_CROP
	};
	
	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void allModItemsBlocksAndDynamicContentAreRegistered(GameTestHelper helper) {
		for (Item item : MOD_ITEMS) {
			helper.assertTrue(TutorialMod.MOD_ID.equals(BuiltInRegistries.ITEM.getKey(item).getNamespace()),
					"Every custom item should have a tutorialmod registry ID");
		}
		for (Block block : MOD_BLOCKS) {
			helper.assertTrue(TutorialMod.MOD_ID.equals(BuiltInRegistries.BLOCK.getKey(block).getNamespace()),
					"Every custom block should have a tutorialmod registry ID");
		}
		helper.assertTrue(TutorialMod.MOD_ID.equals(BuiltInRegistries.MOB_EFFECT.getKey(ModEffects.STINKY.value()).getNamespace()),
				"Stinky effect should be registered");
		helper.assertTrue(TutorialMod.MOD_ID.equals(BuiltInRegistries.POTION.getKey(ModPotions.STINKY_POTION.value()).getNamespace()),
				"Stinky potion should be registered");
		helper.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
				.getOrThrow(ModEnchantments.EXP_DUPLICATOR);
		helper.getLevel().registryAccess().lookupOrThrow(Registries.ITEM)
				.getOrThrow(ModTags.Items.EXP_DUPLICATOR_ENCHANTABLE);
		helper.succeed();
	}
	
	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void magicBlockGlowsAndConvertsItems(GameTestHelper helper) {
		BlockPos pos = new BlockPos(2, 1, 2);
		helper.setBlock(pos, ModBlocks.MAGIC_BLOCK);
		Zombie zombie = helper.spawn(EntityType.ZOMBIE, pos.east());
		var item = helper.spawnItem(Items.IRON_INGOT, pos);
		BlockState state = helper.getBlockState(pos);
		
		ModBlocks.MAGIC_BLOCK.stepOn(helper.getLevel(), helper.absolutePos(pos), state, zombie);
		ModBlocks.MAGIC_BLOCK.stepOn(helper.getLevel(), helper.absolutePos(pos), state, item);
		
		helper.assertTrue(zombie.hasEffect(net.minecraft.world.effect.MobEffects.GLOWING),
				"Magic Block should apply Glowing to living entities");
		helper.assertTrue(item.getItem().is(Items.DIAMOND) && item.getItem().getCount() == 4,
				"Magic Block should turn an Iron Ingot into four Diamonds");
		helper.succeed();
	}
	
	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void lampTogglesAndChiselConvertsBlocks(GameTestHelper helper) {
		BlockPos lampPos = new BlockPos(1, 1, 1);
		helper.setBlock(lampPos, ModBlocks.FLUORITE_LAMP);
		ServerPlayer player = makePlayer(helper, lampPos);
		helper.useBlock(lampPos, player);
		helper.assertTrue(helper.getBlockState(lampPos).getValue(FluoriteLampBlock.CLICKED),
				"Using the fluorite lamp should switch it on");
		helper.useBlock(lampPos, player);
		helper.assertTrue(!helper.getBlockState(lampPos).getValue(FluoriteLampBlock.CLICKED),
				"Using the fluorite lamp again should switch it off");
		
		BlockPos stonePos = new BlockPos(3, 1, 1);
		helper.setBlock(stonePos, Blocks.STONE);
		ItemStack chisel = new ItemStack(ModItems.CHISEL);
		player.setItemInHand(InteractionHand.MAIN_HAND, chisel);
		helper.useBlock(stonePos, player);
		helper.assertTrue(helper.getBlockState(stonePos).is(Blocks.STONE_BRICKS),
				"Chisel should convert stone into stone bricks");
		helper.assertTrue(helper.absolutePos(stonePos).equals(chisel.get(ModDataComponents.COORDINATES)),
				"Chisel should store the position of its most recent conversion");
		helper.assertTrue(player.getStats().getValue(ModStats.CHISEL_USED_STAT) == 1,
				"Chisel should increment its custom usage statistic");
		helper.succeed();
	}
	
	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void cropsAndBerryBushBehaveAsExpected(GameTestHelper helper) {
		BlockPos ricePos = new BlockPos(2, 1, 2);
		helper.setBlock(ricePos.below(), Blocks.WATER);
		helper.setBlock(ricePos, ModBlocks.RICE_CROP);
		helper.assertTrue(helper.getBlockState(ricePos).canSurvive(helper.getLevel(), helper.absolutePos(ricePos)),
				"Rice crop should survive above water");
		BlockPos dryRicePos = new BlockPos(4, 1, 2);
		helper.assertTrue(!ModBlocks.RICE_CROP.defaultBlockState().canSurvive(helper.getLevel(), helper.absolutePos(dryRicePos)),
				"Rice crop should not survive without water beneath it");
		helper.assertTrue(ModBlocks.STRAWBERRY_CROP.defaultBlockState().getValue(StrawberryCropBlock.AGE) == 0
						&& ((StrawberryCropBlock) ModBlocks.STRAWBERRY_CROP).getMaxAge() == 5,
				"Strawberry crop should start at age zero and grow through five stages");
		
		BlockPos bushPos = new BlockPos(6, 1, 2);
		BlockState grownBush = ModBlocks.HONEY_BERRY_BUSH.defaultBlockState()
				.setValue(SweetBerryBushBlock.AGE, SweetBerryBushBlock.MAX_AGE);
		helper.setBlock(bushPos, grownBush);
		ServerPlayer player = makePlayer(helper, bushPos);
		helper.useBlock(bushPos, player);
		helper.assertTrue(helper.getBlockState(bushPos).getValue(SweetBerryBushBlock.AGE) == 1,
				"Harvesting a grown honey-berry bush should reset its age to one");
		helper.succeed();
	}
	
	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void bedrockMiningPickaxeCanDamageBedrock(GameTestHelper helper) {
		Player player = helper.makeMockPlayer(GameType.SURVIVAL);
		BlockPos pos = helper.absolutePos(new BlockPos(2, 1, 2));
		BlockState bedrock = Blocks.BEDROCK.defaultBlockState();
		player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(ModItems.BEDROCK_PICKAXE));
		float customProgress = bedrock.getDestroyProgress(player, helper.getLevel(), pos);
		player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.DIAMOND_PICKAXE));
		float vanillaProgress = bedrock.getDestroyProgress(player, helper.getLevel(), pos);
		helper.assertTrue(customProgress > 0.0F && vanillaProgress == 0.0F,
				"Bedrock Pickaxe should mine bedrock while a vanilla pickaxe cannot; custom="
						+ customProgress + ", vanilla=" + vanillaProgress + ", creative=" + player.isCreative());
		helper.succeed();
	}
	
	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void kaupenBowFiresAndProvidesItsBuffs(GameTestHelper helper) {
		ServerPlayer player = makePlayer(helper, new BlockPos(2, 1, 2));
		player.setYRot(0.0F);
		player.setXRot(0.0F);
		ItemStack bow = new ItemStack(ModItems.KAUPEN_BOW);
		player.setItemInHand(InteractionHand.MAIN_HAND, bow);
		ModItems.KAUPEN_BOW.inventoryTick(bow, helper.getLevel(), player, 0, true);
		helper.assertTrue(player.hasEffect(net.minecraft.world.effect.MobEffects.REGENERATION)
						&& player.hasEffect(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE),
				"Holding the Kaupen Bow should grant its passive buffs");
		
		var target = helper.spawn(EntityType.COW, new BlockPos(2, 1, 6));
		player.startUsingItem(InteractionHand.MAIN_HAND);
		int duration = ModItems.KAUPEN_BOW.getUseDuration(bow, player);
		((KaupenBowItem) ModItems.KAUPEN_BOW).releaseUsing(bow, helper.getLevel(), player, duration - 1);
		List<AbstractArrow> arrows = helper.getLevel().getEntitiesOfClass(AbstractArrow.class,
				player.getBoundingBox().inflate(16.0));
		helper.assertTrue(!arrows.isEmpty(), "Kaupen Bow should fire without an arrow in inventory");
		AbstractArrow arrow = arrows.get(0);
		helper.assertTrue(arrow.isNoGravity() && arrow.isCritArrow(), "Kaupen Bow arrow should be critical and ignore gravity");
		boolean arrowHit = target.hurt(helper.getLevel().damageSources().arrow(arrow, player), 1.0F);
		helper.assertTrue(arrowHit && target.hasEffect(net.minecraft.world.effect.MobEffects.GLOWING)
						&& target.hasEffect(net.minecraft.world.effect.MobEffects.POISON)
						&& target.hasEffect(net.minecraft.world.effect.MobEffects.WITHER),
				"A critical Kaupen Bow arrow hit should apply its status effects; hit=" + arrowHit
						+ ", glowing="
						+ target.hasEffect(net.minecraft.world.effect.MobEffects.GLOWING));
		helper.succeed();
	}
	
	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void sculkbeamStaffHitsTargetsAndProvidesItsBuffs(GameTestHelper helper) {
		ServerPlayer player = makePlayer(helper, new BlockPos(2, 1, 2));
		BlockPos origin = helper.absolutePos(new BlockPos(2, 1, 2));
		player.setPos(origin.getX() + 0.5, origin.getY(), origin.getZ() + 0.5);
		player.setYRot(0.0F);
		player.setXRot(0.0F);
		ItemStack staff = new ItemStack(ModItems.SCULKBEAM_STAFF);
		player.setItemInHand(InteractionHand.MAIN_HAND, staff);
		ModItems.SCULKBEAM_STAFF.inventoryTick(staff, helper.getLevel(), player, 0, true);
		Zombie target = helper.spawn(EntityType.ZOMBIE, new BlockPos(2, 1, 7));
		
		SculkbeamStaffItem.fireSonicBeam(helper.getLevel(), player, InteractionHand.MAIN_HAND);
		helper.assertTrue(!target.isAlive(), "Sculkbeam should kill a living target in its path");
		helper.assertTrue(player.hasEffect(net.minecraft.world.effect.MobEffects.REGENERATION)
						&& player.hasEffect(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE),
				"Holding the Sculkbeam Staff should grant its passive buffs");
		helper.succeed();
	}
	
	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void spectreStaffShotAppliesDamageAndDebuffs(GameTestHelper helper) {
		ServerPlayer player = makePlayer(helper, new BlockPos(2, 1, 2));
		player.setYRot(0.0F);
		player.setXRot(0.0F);
		player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(ModItems.SPECTRE_STAFF));
		Zombie target = helper.spawn(EntityType.ZOMBIE, new BlockPos(2, 1, 7));
		float initialHealth = target.getHealth();
		
		ModItems.SPECTRE_STAFF.use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
		helper.assertTrue(target.getHealth() < initialHealth, "Spectre Staff shot should damage a target through blocks");
		helper.assertTrue(target.hasEffect(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN)
						&& target.hasEffect(net.minecraft.world.effect.MobEffects.WEAKNESS)
						&& target.hasEffect(net.minecraft.world.effect.MobEffects.GLOWING),
				"Spectre Staff shot should apply its debuffs");
		helper.succeed();
	}
	
	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void spectreStaffSummonsVexesAlliedToPlayers(GameTestHelper helper) {
		ServerPlayer player = makePlayer(helper, new BlockPos(2, 1, 2));
		player.setYRot(0.0F);
		player.setPose(Pose.CROUCHING);
		player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(ModItems.SPECTRE_STAFF));
		helper.spawn(EntityType.ZOMBIE, new BlockPos(2, 1, 7));
		
		ModItems.SPECTRE_STAFF.use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
		List<Vex> vexes = helper.getLevel().getEntitiesOfClass(Vex.class, player.getBoundingBox().inflate(12.0));
		helper.assertTrue(vexes.size() == 2,
				"Sneak-using the Spectre Staff should summon two vexes; found " + vexes.size());
		helper.assertTrue(vexes.stream().allMatch(vex -> vex.isAlliedTo(player)
						&& vex.getTags().contains(SpectreStaffItem.SPECTRE_VEX_TAG)),
				"Spectre Staff vexes should be tagged and allied to players");
		helper.succeed();
	}
	
	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void spectreStaffBlinkMovesPlayerAndGrantsProtection(GameTestHelper helper) {
		ServerPlayer player = makePlayer(helper, new BlockPos(2, 1, 2));
		player.setYRot(0.0F);
		player.setXRot(0.0F);
		player.setSprinting(true);
		player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(ModItems.SPECTRE_STAFF));
		Vec3 start = player.position();
		
		ModItems.SPECTRE_STAFF.use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
		helper.assertTrue(start.distanceTo(player.position()) > 1.0,
				"Sprint-using the Spectre Staff should blink the player forward");
		helper.assertTrue(player.hasEffect(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE)
						&& player.hasEffect(net.minecraft.world.effect.MobEffects.INVISIBILITY),
				"Spectre Staff blink should grant brief protection and invisibility");
		helper.succeed();
	}
	
	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void expDuplicatorBoostsMobAndMiningExperience(GameTestHelper helper) {
		ServerPlayer player = makePlayer(helper, new BlockPos(2, 1, 2));
		ItemStack levelTwoTool = enchantedStack(helper, ModItems.FLUORITE_SWORD, 2);
		player.setItemInHand(InteractionHand.MAIN_HAND, levelTwoTool);
		Zombie zombie = helper.spawn(EntityType.ZOMBIE, new BlockPos(2, 1, 4));
		int beforeMobXp = player.totalExperience;
		zombie.hurt(helper.getLevel().damageSources().playerAttack(player), 1000.0F);
		int mobXp = player.totalExperience - beforeMobXp;
		helper.assertTrue(mobXp > 0 && mobXp % 2_000_000 == 0,
				"Level II Exp Duplicator should immediately multiply player-kill XP by two million");
		
		ItemStack levelThreeTool = enchantedStack(helper, ModItems.FLUORITE_PICKAXE, 3);
		player.setItemInHand(InteractionHand.MAIN_HAND, levelThreeTool);
		int beforeMiningXp = player.totalExperience;
		BlockPos orePos = helper.absolutePos(new BlockPos(4, 1, 2));
		boolean[] miningGranted = {false};
		ExpDuplicator.withMiningContext(player, levelThreeTool,
				() -> miningGranted[0] = ExpDuplicator.grantMiningExperience(helper.getLevel(), 2));
		helper.assertTrue(miningGranted[0] && player.totalExperience - beforeMiningXp == 6_000_000,
				"Level III Exp Duplicator should grant six million XP for a two-point ore award");
		helper.succeed();
	}
	
	@GameTest(template = FabricGameTest.EMPTY_STRUCTURE)
	public void stinkyEffectIsRegisteredAndTicksEveryTick(GameTestHelper helper) {
		helper.assertTrue(ModEffects.STINKY.value().shouldApplyEffectTickThisTick(1, 0),
				"Stinky should attempt its effect tick each tick");
		helper.assertTrue(ModPotions.STINKY_POTION.value() != null,
				"Stinky Potion should resolve from the potion registry");
		helper.succeed();
	}
	
	@SuppressWarnings("removal")
	private static ServerPlayer makePlayer(GameTestHelper helper, BlockPos relativePos) {
		ServerPlayer player = helper.makeMockServerPlayerInLevel();
		BlockPos pos = helper.absolutePos(relativePos);
		player.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
		return player;
	}
	
	private static ItemStack enchantedStack(GameTestHelper helper, Item item, int level) {
		ItemStack stack = new ItemStack(item);
		var enchantment = helper.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
				.getOrThrow(ModEnchantments.EXP_DUPLICATOR);
		EnchantmentHelper.updateEnchantments(stack, enchantments -> enchantments.set(enchantment, level));
		return stack;
	}
}