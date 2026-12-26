package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * OblakoBox — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class OblakoBoxScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"Бэкап координат базы: сегодня, 14:32 — успешно",
			"Свободно места: 48/50 слотов",
			"Квест: восстанови инвентарь из бэкапа после смерти"
	);

	public OblakoBoxScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.OBLAKOBOX);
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
