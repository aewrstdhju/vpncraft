package com.vpncraft.client.gui;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.network.ClientPlayNetworking;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

import com.vpncraft.data.AppDef;
import com.vpncraft.data.VpnType;
import com.vpncraft.item.VpnCardItem;
import com.vpncraft.network.payload.ConnectVpnPayload;

/**
 * Lets the player pick a VPN card already in their inventory (or buy one —
 * wiring the "buy" button to {@code BuyVpnCardPayload} is left to the full
 * phone-UI pass, this screen focuses on the connect step) and send
 * {@link ConnectVpnPayload} to open a slot for {@code app}.
 */
public class VpnPurchaseScreen extends Screen {

	private final Screen parent;
	private final AppDef app;

	public VpnPurchaseScreen(Screen parent, AppDef app) {
		super(Text.translatable("gui.vpncraft.connect_vpn"));
		this.parent = parent;
		this.app = app;
	}

	@Override
	protected void init() {
		var player = MinecraftClient.getInstance().player;
		List<Integer> eligibleSlots = new ArrayList<>();
		if (player != null) {
			var inventory = player.getInventory();
			for (int i = 0; i < inventory.size(); i++) {
				ItemStack stack = inventory.getStack(i);
				if (stack.getItem() instanceof VpnCardItem card
						&& (card.flexCategory().isEmpty() || card.flexCategory().get() == app.category())) {
					eligibleSlots.add(i);
				}
			}
		}

		int y = height / 2 - eligibleSlots.size() * 11;
		for (int slotIndex : eligibleSlots) {
			ItemStack stack = player.getInventory().getStack(slotIndex);
			VpnCardItem card = (VpnCardItem) stack.getItem();
			int finalSlotIndex = slotIndex;
			addDrawableChild(ButtonWidget.builder(Text.literal(card.type().name() + (card.isFlex() ? " (Flex)" : "")),
							button -> connect(finalSlotIndex))
					.dimensions(width / 2 - 80, y, 160, 20)
					.build());
			y += 22;
		}

		addDrawableChild(ButtonWidget.builder(Text.translatable("gui.vpncraft.back"), button ->
						MinecraftClient.getInstance().setScreen(parent))
				.dimensions(width / 2 - 60, height - 30, 120, 20)
				.build());
	}

	private void connect(int inventorySlot) {
		ClientPlayNetworking.send(new ConnectVpnPayload(inventorySlot, app.id()));
		MinecraftClient.getInstance().setScreen(parent);
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		context.fill(0, 0, width, height, 0x60000000);
		super.render(context, mouseX, mouseY, delta);
	}

	@Override
	public boolean shouldPause() {
		return false;
	}
}
