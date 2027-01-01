package net.twostone13c.tutorialmod.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.twostone13c.tutorialmod.TutorialMod;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.datagen.ModJukeboxSongs;
import net.twostone13c.tutorialmod.food.ModFoods;
import net.twostone13c.tutorialmod.item.custom.*;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.function.Function;

public class ModItems {
	public static final Item FLUORITE = registerItem("fluorite", Item::new);
	public static final Item RAW_FLUORITE = registerItem("raw_fluorite", Item::new);
	
	public static final Item CHISEL = registerItem("chisel", properties -> new ChiselItem(properties.
			durability(450)));

	public static final Item STRAWBERRY = registerItem("strawberry", properties -> new Item(properties
			.food(ModFoods.STRAWBERRY)) {
		@Override
		public void appendHoverText(@NonNull ItemStack itemStack, Item.TooltipContext context,
									@NonNull List<Component> tooltip, @NonNull TooltipFlag tooltipFlag) {
			tooltip.add(Component.translatable("tooltip.tutorialmod.strawberry"));
			
			super.appendHoverText(itemStack, context, tooltip, tooltipFlag);
		}
	});
	
	public static final Item HONEY_BERRIES = registerItem("honey_berries", properties -> new BlockItem(
			ModBlocks.HONEY_BERRY_BUSH, properties.food(ModFoods.HONEY_BERRIES)) {
		@Override
		public ItemStack finishUsingItem(ItemStack stack, Level level, net.minecraft.world.entity.LivingEntity entity) {
			ItemStack result = super.finishUsingItem(stack, level, entity);
			List.of(MobEffects.POISON, MobEffects.WITHER, MobEffects.HARM, MobEffects.WEAKNESS,
					MobEffects.DIG_SLOWDOWN, MobEffects.MOVEMENT_SLOWDOWN, MobEffects.BLINDNESS, MobEffects.DARKNESS,
					MobEffects.CONFUSION, MobEffects.LEVITATION, MobEffects.HUNGER, MobEffects.UNLUCK,
					MobEffects.BAD_OMEN).forEach(entity::removeEffect);
			return result;
		}
	});
	
	public static final Item OBSIDIAN_PICKAXE = registerItem("obsidian_pickaxe",
			properties -> new PickaxeItem(ModToolMaterials.OBSIDIAN,
					properties.attributes(DiggerItem.createAttributes(ModToolMaterials.OBSIDIAN, 5.0f, -1.8f))));
	
	public static final Item BEDROCK_PICKAXE = registerItem("bedrock_pickaxe", properties -> new BedrockPickaxeItem(
			ModToolMaterials.BEDROCK,
			properties.attributes(DiggerItem.createAttributes(ModToolMaterials.BEDROCK, 15.0f, -0.5f))));
	
	public static final Item COMBUSTIBLE_SPORES = registerItem("combustible_spores",
			properties -> new Item(properties.stacksTo(16)));

	public static final Item FLUORITE_SWORD = registerItem("fluorite_sword",
			properties -> new SwordItem(ModToolMaterials.FLUORITE,
					properties.attributes(SwordItem.createAttributes(ModToolMaterials.FLUORITE, 3, -2.4f))));
	public static final Item FLUORITE_PICKAXE = registerItem("fluorite_pickaxe",
			properties -> new PickaxeItem(ModToolMaterials.FLUORITE,
					properties.attributes(DiggerItem.createAttributes(ModToolMaterials.FLUORITE, 1, -2.8f))));
	public static final Item FLUORITE_SHOVEL = registerItem("fluorite_shovel",
			properties -> new ShovelItem(ModToolMaterials.FLUORITE,
					properties.attributes(DiggerItem.createAttributes(ModToolMaterials.FLUORITE, 1.5f, 3.0f))));
	public static final Item FLUORITE_AXE = registerItem("fluorite_axe",
			properties -> new AxeItem(ModToolMaterials.FLUORITE,
					properties.attributes(DiggerItem.createAttributes(ModToolMaterials.FLUORITE, 6f, -3.2f))));
	public static final Item FLUORITE_HOE = registerItem("fluorite_hoe",
			properties -> new HoeItem(ModToolMaterials.FLUORITE,
					properties.attributes(DiggerItem.createAttributes(ModToolMaterials.FLUORITE, 0f, -3.0f))));
	public static final Item FLUORITE_SPEAR = registerItem("fluorite_spear",
			properties -> new SwordItem(ModToolMaterials.FLUORITE,
					properties.attributes(SwordItem.createAttributes(ModToolMaterials.FLUORITE, 10, -2.4f))));
	
	public static final Item KAUPEN_BOW = registerItem("kaupen_bow",
			properties -> new KaupenBowItem(properties.durability(750)));
	
	public static final Item SCULKBEAM_STAFF = registerItem("sculkbeam_staff",
			properties -> new SculkbeamStaffItem(properties.stacksTo(1)));
	
	public static final Item SPECTRE_STAFF = registerItem("spectre_staff",
			properties -> new SpectreStaffItem(properties.stacksTo(1)));

	public static final Item FLUORITE_HELMET = registerItem("fluorite_helmet",
			properties -> new ArmorItem(ModArmorMaterials.FLUORITE_ARMOR_MATERIAL, ArmorItem.Type.HELMET, properties));
	public static final Item FLUORITE_CHESTPLATE = registerItem("fluorite_chestplate",
			properties -> new ArmorItem(ModArmorMaterials.FLUORITE_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE, properties));
	public static final Item FLUORITE_LEGGINGS = registerItem("fluorite_leggings",
			properties -> new ArmorItem(ModArmorMaterials.FLUORITE_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS, properties));
	public static final Item FLUORITE_BOOTS = registerItem("fluorite_boots",
			properties -> new ArmorItem(ModArmorMaterials.FLUORITE_ARMOR_MATERIAL, ArmorItem.Type.BOOTS, properties));

	public static final Item FLUORITE_HORSE_ARMOR = registerItem("fluorite_horse_armor",
			properties -> new AnimalArmorItem(ModArmorMaterials.FLUORITE_ARMOR_MATERIAL,
					AnimalArmorItem.BodyType.EQUESTRIAN, false, properties));

	public static final Item STRAWBERRY_SEEDS = registerItem("strawberry_seeds",
			properties -> new BlockItem(ModBlocks.STRAWBERRY_CROP, properties));

	public static final Item RICE_SHOOT = registerItem("rice_shoot",
			properties -> new PlaceOnWaterBlockItem(ModBlocks.RICE_CROP, properties));

	public static final Item BAR_BRAWL_MUSIC_DISC = registerItem("bar_brawl_music_disc",
			properties -> new Item(properties
					.jukeboxPlayable(ModJukeboxSongs.BAR_BRAWL_KEY)
					.stacksTo(1)
					.rarity(Rarity.UNCOMMON)));

	private static Item registerItem(String name, Function<Item.Properties, Item> function) {
		return Registry.register(BuiltInRegistries.ITEM,
				ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, name), function.apply(new Item.Properties()));
	}
	
	public static void registerModItems() {
		TutorialMod.LOGGER.info("Registering Mod Items for " + TutorialMod.MOD_ID);
		
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
			entries.addAfter(Items.NETHERITE_PICKAXE, OBSIDIAN_PICKAXE);
			entries.addAfter(OBSIDIAN_PICKAXE, BEDROCK_PICKAXE);
		});
		
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
			entries.addAfter(Items.IRON_INGOT, FLUORITE);
			entries.addAfter(Items.RAW_IRON, RAW_FLUORITE);
		});
		
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
			entries.addAfter(Items.MUSIC_DISC_OTHERSIDE, BAR_BRAWL_MUSIC_DISC);
		});
		
		FuelRegistry.INSTANCE.add(COMBUSTIBLE_SPORES, 800);
		CompostingChanceRegistry.INSTANCE.add(STRAWBERRY, 0.45f);
		CompostingChanceRegistry.INSTANCE.add(STRAWBERRY_SEEDS, 0.15f);
	}
	
}
