package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * Chirper — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class ChirperScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"@сервер_news: новый босс замечен в Нижнем мире",
			"@крафтер_бот: гайд по автофермам — 340 апвоутов",
			"Квест: прочитай 3 треда с подсказками к боссу"
	);

	public ChirperScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.CHIRPER);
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
