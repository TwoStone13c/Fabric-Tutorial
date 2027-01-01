package net.twostone13c.tutorialmod.item.custom;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.data.ModDataComponents;
import net.twostone13c.tutorialmod.sound.ModSounds;
import net.twostone13c.tutorialmod.stat.ModStats;
import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChiselItem extends Item {
    public static Map<Block, Block> CHISEL_MAP = new HashMap<>(Map.ofEntries(
            Map.entry(Blocks.STONE, Blocks.STONE_BRICKS),
            Map.entry(Blocks.DEEPSLATE, Blocks.DEEPSLATE_BRICKS),
            Map.entry(Blocks.END_STONE, Blocks.END_STONE_BRICKS),
            Map.entry(Blocks.NETHERRACK, Blocks.NETHER_BRICKS),
            Map.entry(Blocks.PACKED_MUD, Blocks.MUD_BRICKS),
            Map.entry(Blocks.POLISHED_BLACKSTONE, Blocks.POLISHED_BLACKSTONE_BRICKS),
            Map.entry(Blocks.TUFF, Blocks.TUFF_BRICKS),
            Map.entry(Blocks.PRISMARINE, Blocks.PRISMARINE_BRICKS),
            Map.entry(Blocks.QUARTZ_BLOCK, Blocks.QUARTZ_BRICKS),
            Map.entry(Blocks.CLAY, Blocks.BRICKS),
            Map.entry(ModBlocks.FLUORITE_BLOCK, ModBlocks.FLUORITE_BRICKS),
            Map.entry(Blocks.IRON_BLOCK, Blocks.DIAMOND_BLOCK)
    ));

    public ChiselItem(Properties properties) {
        super(properties);
    }
	
	@Override
	public @NonNull InteractionResultHolder<ItemStack> use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
		if (player.isCrouching())
			player.getItemInHand(hand).remove(ModDataComponents.COORDINATES);
		
		return super.use(level, player, hand);
	}
	
	@Override
    public @NonNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();

        if (CHISEL_MAP.containsKey(clickedBlock) && !level.isClientSide()) {
            level.setBlockAndUpdate(context.getClickedPos(), CHISEL_MAP.get(clickedBlock).defaultBlockState());

            assert context.getPlayer() != null;
			EquipmentSlot slot = context.getHand() == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
			context.getItemInHand().hurtAndBreak(1, context.getPlayer(), slot);
			level.playSound(null, context.getClickedPos(), ModSounds.CHISEL_USE,
					SoundSource.BLOCKS, 7.5f, 0.8F + level.getRandom().nextFloat() * 0.4F);
			
			context.getItemInHand().set(ModDataComponents.COORDINATES, context.getClickedPos());
			
			context.getPlayer().awardStat(ModStats.CHISEL_USED_STAT, 1);
        }

        return InteractionResult.SUCCESS;
    }

	@Override
	public void appendHoverText(@NonNull ItemStack itemStack, Item.TooltipContext context,
								@NonNull List<Component> tooltip, @NonNull TooltipFlag tooltipFlag) {
		if (Screen.hasShiftDown())
			tooltip.add(Component.translatable("tooltip.tutorialmod.chisel.shift_down"));
		else
			tooltip.add(Component.translatable("tooltip.tutorialmod.chisel"));
		
		if (itemStack.has(ModDataComponents.COORDINATES))
			tooltip.add(Component.literal(
					"Last Block chiseled at " + itemStack.get(ModDataComponents.COORDINATES)));
		
		super.appendHoverText(itemStack, context, tooltip, tooltipFlag);
	}
}
