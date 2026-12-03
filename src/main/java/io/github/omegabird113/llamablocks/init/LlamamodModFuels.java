/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package io.github.omegabird113.llamablocks.init;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.component.DataComponents;

@EventBusSubscriber
public class LlamamodModFuels {
	@SubscribeEvent
	public static void modifyItemComponents(ModifyDefaultComponentsEvent event) {
		event.modify(LlamamodModItems.FARM_SCRAPS.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("llamamod", "fuel/farmscrapsextension")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(LlamamodModBlocks.BANANA_PLANT.get().asItem(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("llamamod", "fuel/banana_plant_extension")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(LlamamodModItems.BANANA.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("llamamod", "fuel/banana_extension")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
	}
}