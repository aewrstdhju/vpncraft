package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * VatsApp — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class VatsAppScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"[Торговец Фёдор] Изумруды по хорошей цене, пиши",
			"[Клан «Редстоунщики»] Новое сообщение (12)",
			"Квест: организуй групповой чат клана — пригласи 4 игроков/NPC"
	);

	public VatsAppScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.VATSAPP);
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
