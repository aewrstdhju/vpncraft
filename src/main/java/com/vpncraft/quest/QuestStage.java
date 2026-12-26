package com.vpncraft.quest;

/**
 * The 3-step arc every Flex-eligible category has, per the design doc:
 * "вводный → основной → мастерский". Stage numbers match
 * {@link com.vpncraft.data.PhoneState#questProgress} directly (0 = none of
 * these done yet).
 */
public enum QuestStage {
	INTRO(1),
	MAIN(2),
	MASTER(3);

	private final int progressValue;

	QuestStage(int progressValue) {
		this.progressValue = progressValue;
	}

	public int progressValue() {
		return progressValue;
	}
}
