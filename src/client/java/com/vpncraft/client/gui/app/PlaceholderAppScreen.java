package com.vpncraft.client.gui.app;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppDef;

/**
 * Generic stand-in feed for any of the 23 apps that don't have a dedicated
 * screen yet. Lets the full 5x5 grid be clicked end-to-end while the
 * remaining app-specific screens are built out one by one (next up, per the
 * design doc's quest table: Threadit, StreamIt, RabotIn — the apps with the
 * earliest quest lines).
 */
public class PlaceholderAppScreen extends AppScreen {

	public PlaceholderAppScreen(Screen phoneScreen, AppDef app) {
		super(phoneScreen, app);
	}

	@Override
	protected void renderFeed(DrawContext context, int mouseX, int mouseY, float delta) {
		context.drawCenteredTextWithShadow(textRenderer,
				Text.translatable("gui.vpncraft.placeholder_feed", Text.translatable(app.translationKey())),
				width / 2, height / 2, 0xAAAAAA);
	}
}
