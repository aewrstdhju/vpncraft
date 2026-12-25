package com.vpncraft.network;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;

import com.vpncraft.VpnCraft;
import com.vpncraft.data.AppDef;
import com.vpncraft.data.AppRegistry;
import com.vpncraft.data.PhoneState;
import com.vpncraft.data.VpnSlot;
import com.vpncraft.item.ModItems;
import com.vpncraft.item.VpnCardItem;
import com.vpncraft.network.payload.BuyVpnCardPayload;
import com.vpncraft.network.payload.ConnectVpnPayload;
import com.vpncraft.data.AppCategory;
import com.vpncraft.data.VpnType;

/**
 * Server-side handlers for the two C2S packets. Every check here is
 * re-validated server-side — the client only ever proposes an action.
 */
public final class VpnNetworking {

	private VpnNetworking() {
	}

	public static void registerServerHandlers() {
		ServerPlayNetworking.registerGlobalReceiver(BuyVpnCardPayload.ID, (payload, context) ->
				context.server().execute(() -> handleBuy(payload, context.player())));

		ServerPlayNetworking.registerGlobalReceiver(ConnectVpnPayload.ID, (payload, context) ->
				context.server().execute(() -> handleConnect(payload, context.player())));
	}

	private static void handleBuy(BuyVpnCardPayload payload, ServerPlayerEntity player) {
		VpnType type;
		try {
			type = VpnType.valueOf(payload.vpnTypeName());
		} catch (IllegalArgumentException e) {
			return;
		}

		PhoneState state = player.getAttachedOrCreate(VpnCraft.PHONE_STATE);

		net.minecraft.item.Item item;
		if (payload.flex()) {
			AppCategory category;
			try {
				category = AppCategory.valueOf(payload.categoryName());
			} catch (IllegalArgumentException e) {
				return;
			}
			if (!category.isFlexEligible() || !state.isUnlocked(type, category)) {
				return; // recipe/quest not unlocked yet — reject silently, client UI shouldn't have allowed this
			}
			item = ModItems.flexCard(type, category);
			if (item == null) {
				return;
			}
			if (!state.spendSimCoins(type.flexPriceSimCoins())) {
				return; // insufficient funds
			}
		} else {
			// Base Trial card needs no quest; Standard/Premium/Group base cards still
			// require *some* category to be unlocked to that tier (any one qualifies,
			// since base cards work on any app). Trial is always available.
			if (type != VpnType.TRIAL) {
				boolean anyCategoryUnlocked = java.util.Arrays.stream(AppCategory.values())
						.filter(AppCategory::isFlexEligible)
						.anyMatch(c -> state.isUnlocked(type, c));
				if (!anyCategoryUnlocked) {
					return;
				}
			}
			item = ModItems.baseCard(type);
			if (!state.spendSimCoins(type.priceSimCoins())) {
				return;
			}
		}

		player.getInventory().offerOrDrop(new ItemStack(item));
		VpnCraft.LOGGER.debug("{} bought a {} VPN card (flex={})", player.getName().getString(), type, payload.flex());
	}

	private static void handleConnect(ConnectVpnPayload payload, ServerPlayerEntity player) {
		ItemStack stack = player.getInventory().getStack(payload.inventorySlot());
		if (!(stack.getItem() instanceof VpnCardItem card)) {
			return;
		}

		AppDef target;
		try {
			target = AppRegistry.byId(payload.appId());
		} catch (IllegalArgumentException e) {
			return;
		}
		if (target.freeByDefault()) {
			return; // already free, nothing to connect
		}
		// A Flex card only works within its own category — reject any mismatch,
		// regardless of what the client claims.
		if (card.flexCategory().isPresent() && card.flexCategory().get() != target.category()) {
			return;
		}

		PhoneState state = player.getAttachedOrCreate(VpnCraft.PHONE_STATE);
		if (!state.hasFreeSlot()) {
			return; // all slots occupied — client should offer "free a slot" first
		}

		long now = player.getEntityWorld().getTime();
		state.slots().add(VpnSlot.create(target.id(), card.type(), now));
		stack.decrement(1);

		player.setAttached(VpnCraft.PHONE_STATE, state);
		VpnCraft.LOGGER.debug("{} connected VPN to {} ({})", player.getName().getString(), target.id(), card.type());
	}
}
