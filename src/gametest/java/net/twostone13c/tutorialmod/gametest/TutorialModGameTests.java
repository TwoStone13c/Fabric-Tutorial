package net.twostone13c.tutorialmod.gametest;

import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.Identifier;
import net.twostone13c.tutorialmod.TutorialMod;
import net.twostone13c.tutorialmod.enchantment.ModEnchantments;
import net.twostone13c.tutorialmod.item.ModItems;

public class TutorialModGameTests {
	@GameTest
	public void modItemsAndEnchantmentAreRegistered(GameTestHelper helper) {
		helper.assertTrue(BuiltInRegistries.ITEM.getKey(ModItems.SPECTRE_STAFF)
						.equals(Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, "spectre_staff")),
				"Spectre Staff should be registered by the mod");
		helper.assertTrue(BuiltInRegistries.ITEM.getKey(ModItems.SCULKBEAM_STAFF)
						.equals(Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, "sculkbeam_staff")),
				"Sculkbeam Staff should be registered by the mod");
		helper.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
				.getOrThrow(ModEnchantments.EXP_DUPLICATOR);
		helper.succeed();
	}
}