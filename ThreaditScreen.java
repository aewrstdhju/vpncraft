package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * Threadit — demo feed. See MuTubeScreen's javadoc for why this isn't
 * server-backed yet.
 */
public class ThreaditScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"r/редстоун: гайд по 16-битному калькулятору — 540 апвоутов",
			"Голосование сообщества: следующий ивент сервера",
			"Квест: выложи гайд по своему рецепту/схеме"
	);

	public ThreaditScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.THREADIT);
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
