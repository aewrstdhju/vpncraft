package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * SnapGhost — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class SnapGhostScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"Одноразовая подсказка: тайник у старого маяка (сгорит через 10с)",
			"Подсказка от NPC Марго получена и исчезла",
			"Квест: часть арки «Фото»"
	);

	public SnapGhostScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.SNAPGHOST);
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
