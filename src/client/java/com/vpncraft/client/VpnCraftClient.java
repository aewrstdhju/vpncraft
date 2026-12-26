package com.vpncraft.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.ActionResult;
import net.minecraft.util.TypedActionResult;

import com.vpncraft.client.gui.PhoneScreen;
import com.vpncraft.item.ModItems;

public class VpnCraftClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		UseItemCallback.EVENT.register((player, world, hand) -> {
			if (!world.isClient()) {
				return TypedActionResult.pass(player.getStackInHand(hand));
			}
			var stack = player.getStackInHand(hand);
			if (stack.getItem() == ModItems.SMARTPHONE) {
				MinecraftClient.getInstance().setScreen(new PhoneScreen());
				return TypedActionResult.success(stack, true);
			}
			return TypedActionResult.pass(stack);
		});
	}
}
