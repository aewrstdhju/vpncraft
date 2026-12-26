package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * InstaGrust — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class InstaGrustScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"Твой скриншот «Замок на холме» — 62 лайка",
			"Новый рекорд! Ещё 12 лайков до звания топ-блогера",
			"Квест: опубликуй первый скриншот постройки"
	);

	public InstaGrustScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.INSTAGRUST);
	}

	@Override
	protected void renderFeed(DrawContext context, int mouseX, int mouseY, float delta) {
		int y = 30;
		for (String entry : DEMO_ENTRIES) {
			context.drawText(textRenderer, Text.literal(entry), 12, y, 0xFFFFFF, false);
			y += 14;
		}
	}
}
