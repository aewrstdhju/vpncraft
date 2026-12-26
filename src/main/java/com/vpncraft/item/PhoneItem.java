package com.vpncraft.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

/**
 * phonecraft:smartphone (kept as item id "smartphone" under the vpncraft mod
 * id — the design doc's "phonecraft:" prefix was a placeholder, the mod id
 * is vpncraft throughout the rest of the doc). Right-click opens the phone
 * UI; the actual Screen is only constructed client-side, in
 * com.vpncraft.client.VpnCraftClient's use-item-callback registration, so
 * this common-code class stays free of any client-only GUI classes.
 */
public class PhoneItem extends Item {

	public PhoneItem(Settings settings) {
		super(settings);
	}

	@Override
	public ActionResult use(World world, net.minecraft.entity.player.PlayerEntity user, Hand hand) {
		// Client-side screen opening is wired up via UseItemCallback in the client
		// entrypoint (VpnCraftClient), which checks world.isClient() there instead.
		// Server side, simply mark the interaction as successful so the client
		// callback fires and swing animations stay in sync.
		return ActionResult.SUCCESS;
	}
}
