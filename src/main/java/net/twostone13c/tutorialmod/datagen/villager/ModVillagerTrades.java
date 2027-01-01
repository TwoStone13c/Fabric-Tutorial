package net.twostone13c.tutorialmod.datagen.villager;

import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.twostone13c.tutorialmod.enchantment.ModEnchantments;
import net.twostone13c.tutorialmod.item.ModItems;

public final class ModVillagerTrades {
	private ModVillagerTrades() {
	}
	
	public static void register() {
		TradeOfferHelper.registerVillagerOffers(VillagerProfession.FARMER, 1, factories -> {
			factories.add(offer(new ItemCost(Items.EMERALD, 1), new ItemStack(ModItems.STRAWBERRY)));
			factories.add(offer(new ItemCost(Items.DIAMOND, 1), new ItemStack(ModItems.STRAWBERRY_SEEDS, 32)));
			factories.add(offer(new ItemCost(Items.EMERALD, 1), new ItemStack(ModItems.STRAWBERRY_SEEDS, 16)));
		});
		TradeOfferHelper.registerVillagerOffers(VillagerProfession.FARMER, 2, factories ->
				factories.add(offer(new ItemCost(Items.EMERALD, 1), new ItemStack(ModItems.HONEY_BERRIES, 32))));
		TradeOfferHelper.registerVillagerOffers(VillagerProfession.MASON, 1, factories ->
				factories.add(offer(new ItemCost(ModItems.FLUORITE, 1), new ItemStack(ModItems.CHISEL))));
		TradeOfferHelper.registerVillagerOffers(VillagerProfession.LIBRARIAN, 1,
				factories -> factories.add(ModVillagerTrades::enchantedBookOffer));
		TradeOfferHelper.registerVillagerOffers(VillagerProfession.TOOLSMITH, 1, factories ->
				factories.add(offer(new ItemCost(Items.IRON_INGOT, 1), new ItemStack(ModItems.FLUORITE, 64))));
		TradeOfferHelper.registerVillagerOffers(VillagerProfession.ARMORER, 3, factories ->
				factories.add(offer(new ItemCost(Items.DIAMOND, 1), new ItemStack(ModItems.FLUORITE_CHESTPLATE))));
		TradeOfferHelper.registerVillagerOffers(VillagerProfession.WEAPONSMITH, 2, factories ->
				factories.add(offer(new ItemCost(Items.BOW, 1), new ItemStack(ModItems.KAUPEN_BOW))));
		TradeOfferHelper.registerVillagerOffers(VillagerProfession.WEAPONSMITH, 3, factories -> {
			factories.add(offer(new ItemCost(Items.ECHO_SHARD, 1), new ItemStack(ModItems.SCULKBEAM_STAFF)));
			factories.add(offer(new ItemCost(Items.SOUL_SAND, 1), new ItemStack(ModItems.SPECTRE_STAFF)));
		});
	}
	
	private static VillagerTrades.ItemListing offer(ItemCost cost, ItemStack result) {
		return (trader, random) -> new MerchantOffer(cost, result.copy(), 64, 300, 5.0F);
	}
	
	private static MerchantOffer enchantedBookOffer(net.minecraft.world.entity.Entity trader, RandomSource random) {
		ItemStack book = new ItemStack(Items.ENCHANTED_BOOK);
		var enchantment = trader.level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
				.getOrThrow(ModEnchantments.EXP_DUPLICATOR);
		EnchantmentHelper.updateEnchantments(book, builder -> builder.set(enchantment, 1));
		return new MerchantOffer(new ItemCost(ModItems.FLUORITE, 1), book, 64, 300, 5.0F);
	}
}
