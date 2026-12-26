package com.vpncraft.quest;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.vpncraft.data.AppCategory.*;
import static com.vpncraft.quest.QuestStage.*;

/**
 * The full quest table from the design doc's "Квесты по категориям
 * (детализация)" section: 11 categories x 3 stages (intro/main/master).
 * Coin rewards aren't given per-quest in the doc (only "фиксированная
 * сумма"), so this scaffold uses a flat 20 / 40 / 80 SIM-coin schedule by
 * stage, roughly matching the doc's quoted Standard/Premium VPN prices
 * (30/80) so a quest reward alone gets a player meaningfully closer to the
 * card its completion unlocks.
 */
public final class QuestRegistry {

	private static final Map<String, QuestDef> QUESTS = new LinkedHashMap<>();

	private QuestRegistry() {
	}

	private static void arc(com.vpncraft.data.AppCategory category, String intro, String main, String master) {
		register(new QuestDef(category, INTRO, intro, 20));
		register(new QuestDef(category, MAIN, main, 40));
		register(new QuestDef(category, MASTER, master, 80));
	}

	private static void register(QuestDef quest) {
		QUESTS.put(quest.id(), quest);
	}

	static {
		arc(VIDEO,
				"Посмотреть 3 туториала и найти клад по подсказке",
				"Собрать актёрский состав для \"сериала\" — доставить 5 NPC в студию",
				"Снять и \"опубликовать\" собственный ролик (фотография постройки + подпись)");

		arc(MESSENGER,
				"Ответить 5 NPC в чате вовремя",
				"Организовать групповой чат клана (пригласить 4 игроков/NPC)",
				"Расшифровать секретное сообщение тайного общества");

		arc(STORAGE_SYNC,
				"Загрузить первый бэкап координат базы",
				"Восстановить утраченный инвентарь из бэкапа после смерти",
				"Настроить общий доступ к карте для всего клана");

		arc(PHOTO,
				"Опубликовать первый скриншот постройки",
				"Набрать 50 \"лайков\" за серию построек",
				"Стать \"топ-блогером\" недели (конкурс с NPC)");

		arc(SHORT_VIDEO,
				"Пройти мини-испытание на скорость",
				"Выиграть 3 испытания подряд",
				"Стать автором вирального тренда (задают игроки на сервере)");

		arc(MICROBLOG_FORUM,
				"Прочитать 3 треда с подсказками к боссу",
				"Выложить гайд по своему рецепту/схеме",
				"Получить 100 \"апвоутов\" сообщества");

		arc(SOCIAL_PORTFOLIO,
				"Вступить в тематическую группу",
				"Продать предмет через барахолку группы",
				"Выставить постройку на конкурс портфолио и выиграть");

		arc(MUSIC,
				"Собрать первый плейлист",
				"Разблокировать баф \"вдохновение\" у костра",
				"Стать резидентным ди-джеем таверны (повторяемый квест)");

		arc(WORK_EDUCATION,
				"Откликнуться на первый контракт",
				"Выполнить контракт на постройку для NPC-работодателя",
				"Пройти курс и получить постоянный бонус к навыку");

		arc(IDEA_BOARD,
				"Сохранить 3 схемы построек",
				"Построить по сохранённой схеме",
				"Опубликовать собственную схему, набрать сохранения");

		arc(STREAM,
				"Посмотреть стрим босса 5 минут",
				"Самому включить стрим и получить первый донат",
				"Собрать донатами сумму на премиум VPN без фарма");
	}

	public static QuestDef get(com.vpncraft.data.AppCategory category, QuestStage stage) {
		return QUESTS.get(category.name().toLowerCase() + "_" + stage.name().toLowerCase());
	}

	public static QuestDef byId(String id) {
		QuestDef def = QUESTS.get(id);
		if (def == null) {
			throw new IllegalArgumentException("Unknown quest id: " + id);
		}
		return def;
	}

	public static List<QuestDef> arcFor(com.vpncraft.data.AppCategory category) {
		List<QuestDef> arc = new ArrayList<>();
		for (QuestStage stage : QuestStage.values()) {
			arc.add(get(category, stage));
		}
		return arc;
	}

	public static Map<String, QuestDef> all() {
		return QUESTS;
	}
}
