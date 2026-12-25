package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * StreamIt — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class StreamItScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"🔴 Live: Бой с боссом подземелья — 230 зрителей",
			"Донаты за эфир: +3 монеты/мин, пока включён стрим",
			"Квест: посмотри стрим босса 5 минут"
	);

	public StreamItScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.STREAMIT);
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
