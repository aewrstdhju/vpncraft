package com.vpncraft.client.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/**
 * The system mailbox (not one of the 23 apps, always available) for
 * notifications and quest-reward payments, per the design doc: "системный
 * почтовик... для уведомлений и приёма оплаты за квесты — он не считается
 * приложением и доступен всегда."
 */
public class MailScreen extends Screen {

	private final Screen parent;

	public MailScreen(Screen parent) {
		super(Text.translatable("gui.vpncraft.mail"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		addDrawableChild(ButtonWidget.builder(Text.translatable("gui.vpncraft.back"), button ->
						MinecraftClient.getInstance().setScreen(parent))
				.dimensions(8, 8, 60, 16)
				.build());
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		context.fill(0, 0, width, height, 0x60000000);
		context.drawCenteredTextWithShadow(textRenderer, getTitle(), width / 2, 10, 0xFFFFFF);
		super.render(context, mouseX, mouseY, delta);
	}

	@Override
	public boolean shouldPause() {
		return false;
	}
}
