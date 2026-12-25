package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * ZvonOk — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class ZvonOkScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"Доска созвонов-контрактов — всегда доступна",
			"Созвон с NPC-работодателем: фриланс-квест, 15–40 монет",
			"Свободное приложение — VPN не требуется"
	);

	public ZvonOkScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.ZVONOK);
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
