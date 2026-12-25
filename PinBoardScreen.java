package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * PinBoard — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class PinBoardScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"Схема: автоматическая сортировка предметов",
			"Схема: ферма тыкв и дынь 9x9",
			"Квест: сохрани 3 схемы построек"
	);

	public PinBoardScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.PINBOARD);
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
