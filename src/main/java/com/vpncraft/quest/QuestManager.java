package com.vpncraft.quest;

import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import com.vpncraft.VpnCraft;
import com.vpncraft.data.AppCategory;
import com.vpncraft.data.PhoneState;

/**
 * Server-side quest completion. This is the single place that should ever
 * raise {@code PhoneState.questProgress} — NPC dialogue trees, advancement
 * criteria, or (today) the {@code /vpncraft quest complete} command should
 * all call into here rather than touching PhoneState directly, so rewards
 * and the mail notification stay consistent no matter the trigger.
 */
public final class QuestManager {

	private QuestManager() {
	}

	/**
	 * @return false if the stage was already completed (or skipped a stage,
	 * e.g. completing MASTER before MAIN) — completion is idempotent and
	 * strictly sequential, matching "вводный → основной → мастерский".
	 */
	public static boolean complete(ServerPlayerEntity player, AppCategory category, QuestStage stage) {
		if (!category.isFlexEligible()) {
			return false; // UTILITY apps (ZvonOk/HubGit) have no quest line
		}

		PhoneState state = player.getAttachedOrCreate(VpnCraft.PHONE_STATE);
		int currentProgress = state.questProgress(category);
		if (currentProgress >= stage.progressValue()) {
			return false; // already done
		}
		if (stage.progressValue() - currentProgress > 1) {
			return false; // would skip a stage
		}

		QuestDef quest = QuestRegistry.get(category, stage);
		state.setQuestProgress(category, stage.progressValue());
		state.addSimCoins(quest.coinReward());
		player.setAttached(VpnCraft.PHONE_STATE, state);

		player.sendMessage(Text.translatable("quest.vpncraft.completed",
				Text.translatable("category.vpncraft." + category.name().toLowerCase()),
				quest.coinReward()).formatted(Formatting.GREEN), false);

		VpnCraft.LOGGER.info("{} completed quest {} ({})", player.getName().getString(), quest.id(), stage);
		return true;
	}
}
