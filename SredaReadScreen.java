package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * SredaRead — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class SredaReadScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"Статья: «Полная история блокировок MuTube» (12 мин чтения)",
			"Лонгрид NPC-автора: «Как я прошёл подземелье без брони»",
			"Квест: часть арки «Микроблог/форум»"
	);

	public SredaReadScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.SREDAREAD);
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
