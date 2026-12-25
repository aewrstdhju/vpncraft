package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * DriveBox — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class DriveBoxScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"Общий доступ: карта базы союзников обновлена",
			"Синхронизация завершена — 3 участника клана",
			"Квест: часть арки «Хранилище/синхронизация»"
	);

	public DriveBoxScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.DRIVEBOX);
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
