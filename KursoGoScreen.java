package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * KursoGo — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class KursoGoScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"Курс «Основы редстоуна» — 3/10 уроков пройдено",
			"Завершите курс для постоянного бонуса к навыку",
			"Квест: пройди курс и получи постоянный бонус к навыку"
	);

	public KursoGoScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.KURSOGO);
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
