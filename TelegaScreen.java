package com.vpncraft.client.gui.app;

import java.util.List;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import com.vpncraft.data.AppRegistry;

/**
 * Telega (Telegram analogue): "Чат с NPC, каналы с квестами". Demo feed —
 * see MuTubeScreen's javadoc for why this isn't server-backed yet.
 */
public class TelegaScreen extends AppScreen {

	private static final List<String> DEMO_ENTRIES = List.of(
			"[Канал: Контрабандист] Первый VPN готов — приходи за картой",
			"[NPC Марго] Ответь мне в течение 5 минут, получишь 10 монет",
			"[Клан «Редстоунщики»] Собираем 4 игроков на групповой чат",
			"[Тайное общество] 🔒 зашифрованное сообщение — нужен SigNull"
	);

	public TelegaScreen(Screen phoneScreen) {
		super(phoneScreen, AppRegistry.TELEGA);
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
