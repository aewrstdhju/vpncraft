package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * FlickNet — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class FlickNetScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"Сезон 2 «Редстоунщики»: вышла серия 4 — подсказка к боссу подземелья",
			"Рекомендуем: док-сериал «История ОблакоBox»",
			"Квест: собери актёрский состав — доставь 5 NPC в студию"
	);

	public FlickNetScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.FLICKNET);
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
