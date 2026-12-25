package com.vpncraft.client.gui.app;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import com.vpncraft.data.AppDef;

/**
 * Base class for every per-app sub-screen (per the design doc: "каждое из
 * 23 приложений — наследник с собственным контентом"). Handles the shared
 * chrome: a back button to the phone's main screen and the "feed" area each
 * subclass fills via {@link #renderFeed}. The actual scrollable list widget
 * (EntryListWidget-based, per the doc) lives in subclasses since each app's
 * entry type differs (video, chat message, marketplace listing, ...).
 */
public abstract class AppScreen extends Screen {

	protected final Screen phoneScreen;
	protected final AppDef app;

	protected AppScreen(Screen phoneScreen, AppDef app) {
		super(Text.translatable(app.translationKey()));
		this.phoneScreen = phoneScreen;
		this.app = app;
	}

	@Override
	protected void init() {
		addDrawableChild(ButtonWidget.builder(Text.translatable("gui.vpncraft.back"), button ->
						MinecraftClient.getInstance().setScreen(phoneScreen))
				.dimensions(8, 8, 60, 16)
				.build());
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		context.fill(0, 0, width, height, 0x60000000);
		context.drawCenteredTextWithShadow(textRenderer, getTitle(), width / 2, 10, 0xFFFFFF);
		renderFeed(context, mouseX, mouseY, delta);
		super.render(context, mouseX, mouseY, delta);
	}

	/** Subclasses draw their scrollable feed / list content here. */
	protected abstract void renderFeed(DrawContext context, int mouseX, int mouseY, float delta);

	@Override
	public boolean shouldPause() {
		return false;
	}
}
