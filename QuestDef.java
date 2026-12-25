package com.vpncraft.quest;

import com.vpncraft.data.AppCategory;

/**
 * One quest from the design doc's "Квесты по категориям (детализация)"
 * table: a single row (intro/main/master) for one category, with its
 * description and the fixed SIM-coin reward paid on completion. Completing
 * a stage also raises {@code PhoneState.questProgress(category)} to at
 * least this stage's value, which is what gates Standard/Premium/Group VPN
 * card recipes (see {@code PhoneState#isUnlocked}).
 *
 * @param coinReward SIM-coins paid out, per "Награда — рецепт... и
 *                   фиксированная сумма SIM-коинов"
 */
public record QuestDef(AppCategory category, QuestStage stage, String descriptionRu, int coinReward) {

	public String id() {
		return category.name().toLowerCase() + "_" + stage.name().toLowerCase();
	}
}
