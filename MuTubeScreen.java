package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * MuTube (YouTube analogue): "Смотреть ролики, получать игровые
 * 'тренды'-подсказки по крафту". A real implementation would back this
 * scrollable feed with server-synced quest/video entries; this scaffold
 * renders a static demo list to validate the AppScreen → feed plumbing.
 */
public class MuTubeScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"Тренд: как сделать автоферму тыкв за 3 шага",
			"Клад найден! Координаты в описании (спроси NPC光)",
			"Обзор: лучшие редстоун-схемы недели",
			"Квест: посмотри ещё 2 туториала для «вводного» квеста категории Видео"
	);

	public MuTubeScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.MUTUBE);
	}

	@Override
	protected void renderFeed(DrawContext context, int mouseX, int mouseY, float delta) {
		int y = 30;
		for (String entry : DEMO_ENTRIES) {
			context.drawText(textRenderer, Text.literal("▶ " + entry), 12, y, 0xFFFFFF, false);
			y += 14;
		}
	}
}
