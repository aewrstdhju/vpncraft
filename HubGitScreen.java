package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * HubGit — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class HubGitScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"Открытые чертежи: 16-битный ALU, автоферма, элитра-трамплин",
			"Pull request от игрока Den4ick: оптимизация фермы",
			"Свободное приложение — VPN не требуется"
	);

	public HubGitScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.HUBGIT);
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
