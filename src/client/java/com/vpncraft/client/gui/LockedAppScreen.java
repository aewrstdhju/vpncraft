package com.vpncraft.client.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import com.vpncraft.data.AppDef;

/**
 * "Доступ ограничен" — shown instead of crashing or hiding the content when
 * a locked app is tapped. Offers "Подключить VPN", which opens the VPN
 * purchase/connect flow for this specific app.
 */
public class LockedAppScreen extends Screen {

	private final Screen parent;
	private final AppDef app;

	public LockedAppScreen(Screen parent, AppDef app) {
		super(Text.translatable("gui.vpncraft.access_restricted"));
		this.parent = parent;
		this.app = app;
	}

	@Override
	protected void init() {
		int centerX = width / 2;
		int centerY = height / 2;

		addDrawableChild(ButtonWidget.builder(Text.translatable("gui.vpncraft.connect_vpn"), button ->
						MinecraftClient.getInstance().setScreen(new VpnPurchaseScreen(parent, app)))
				.dimensions(centerX - 60, centerY + 10, 120, 20)
				.build());

		addDrawableChild(ButtonWidget.builder(Text.translatable("gui.vpncraft.back"), button ->
						MinecraftClient.getInstance().setScreen(parent))
				.dimensions(centerX - 60, centerY + 34, 120, 20)
				.build());
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		context.fill(0, 0, width, height, 0x60000000);
		super.render(context, mouseX, mouseY, delta);
		context.drawCenteredTextWithShadow(textRenderer,
				Text.translatable("gui.vpncraft.access_restricted_body", Text.translatable(app.translationKey())),
				width / 2, height / 2 - 20, 0xFF5555);
	}

	@Override
	public boolean shouldPause() {
		return false;
	}
}
