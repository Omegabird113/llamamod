package io.github.omegabird113.llamablocks.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;

import io.github.omegabird113.llamablocks.procedures.GoldenBannanaPlayerFinishesUsingItemProcedure;

public class GoldenBannanaItem extends Item {
	public GoldenBannanaItem() {
		super(new Item.Properties().food((new FoodProperties.Builder()).nutrition(5).saturationModifier(1f).build()));
	}

	@Override
	public int getUseDuration(ItemStack itemstack, LivingEntity livingEntity) {
		return 18;
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack usedItemstack = itemstack.copy();
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		GoldenBannanaPlayerFinishesUsingItemProcedure.execute(world, entity);
		return retval;
	}
}