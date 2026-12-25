package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * TopTok — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class TopTokScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"Испытание на скорость: собери 10 блоков за 30 секунд — НАЧАТЬ",
			"Серия побед: 2/3 — выиграй ещё одно испытание подряд",
			"В тренде: #виральныйредстоун"
	);

	public TopTokScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.TOPTOK);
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
