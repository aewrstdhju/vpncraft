package com.vpncraft.item;

import java.util.Optional;

import net.minecraft.item.Item;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import com.vpncraft.data.AppCategory;
import com.vpncraft.data.VpnType;

import java.util.List;

/**
 * A VPN card: redeemed through the phone's "Connect VPN" flow to open a
 * slot on a chosen app. Each (type, flexCategory) combination is its own
 * registered Item instance (see {@link ModItems}) rather than one item with
 * NBT/component data — simpler, and lets JEI/REI-style mods and recipes
 * treat them as ordinary distinct items.
 *
 * @see com.vpncraft.network.payload.ConnectVpnPayload
 */
public class VpnCardItem extends Item {

	private final VpnType type;
	/** Empty for a base card (any unlocked app); present for a Flex card (one category only). */
	private final Optional<AppCategory> flexCategory;

	public VpnCardItem(Settings settings, VpnType type, Optional<AppCategory> flexCategory) {
		super(settings);
		this.type = type;
		this.flexCategory = flexCategory;
	}

	public VpnType type() {
		return type;
	}

	public Optional<AppCategory> flexCategory() {
		return flexCategory;
	}

	public boolean isFlex() {
		return flexCategory.isPresent();
	}

	public int priceSimCoins() {
		return isFlex() ? type.flexPriceSimCoins() : type.priceSimCoins();
	}

	@Override
	public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType tooltipType) {
		tooltip.add(Text.translatable("tooltip.vpncraft.vpn_duration", type.durationTicks() / 20 / 60)
				.formatted(Formatting.GRAY));
		flexCategory.ifPresent(category -> tooltip.add(
				Text.translatable("tooltip.vpncraft.flex_category", Text.translatable("category.vpncraft." + category.name().toLowerCase()))
						.formatted(Formatting.AQUA)));
		if (type.earlyDisconnectChance() > 0) {
			tooltip.add(Text.translatable("tooltip.vpncraft.early_disconnect_warning").formatted(Formatting.RED));
		}
	}
}
