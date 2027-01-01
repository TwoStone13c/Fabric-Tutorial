package net.twostone13c.tutorialmod.item;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.twostone13c.tutorialmod.tags.ModTags;

public class ModToolMaterials {
	public static final Tier OBSIDIAN = new ModTier(
			ModTags.Blocks.INCORRECT_FOR_OBSIDIAN_TOOL, 25000, 20.0f, 6.0f, 20,
			ModTags.Items.OBSIDIAN_TOOL_MATERIALS);
	public static final Tier BEDROCK = new ModTier(
			ModTags.Blocks.INCORRECT_FOR_BEDROCK_TOOL, 1000000, 75.0f, 20.0f, 50,
			ModTags.Items.BEDROCK_TOOL_MATERIALS);
	public static final Tier FLUORITE = new ModTier(
			ModTags.Blocks.INCORRECT_FOR_FLUORITE_TOOL, 1200, 5.0f, 4.0f, 20,
			ModTags.Items.FLUORITE_REPAIR);
	
	private record ModTier(TagKey<Block> incorrectBlocksForDrops, int uses, float speed,
						   float attackDamageBonus, int enchantmentValue, TagKey<Item> repairItems) implements Tier {
		@Override
		public int getUses() {
			return uses;
		}
		
		@Override
		public float getSpeed() {
			return speed;
		}
		
		@Override
		public float getAttackDamageBonus() {
			return attackDamageBonus;
		}
		
		@Override
		public int getEnchantmentValue() {
			return enchantmentValue;
		}
		
		@Override
		public TagKey<Block> getIncorrectBlocksForDrops() {
			return incorrectBlocksForDrops;
		}
		
		@Override
		public Ingredient getRepairIngredient() {
			return Ingredient.of(repairItems);
		}
	}
}
