package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * RabotIn — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class RabotInScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"Вакансия: шахтёр на контракт — 20 монет, 2 дня",
			"Вакансия: постройка фермы для NPC-работодателя — 30 монет",
			"Квест: откликнись на первый контракт"
	);

	public RabotInScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.RABOTIN);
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
