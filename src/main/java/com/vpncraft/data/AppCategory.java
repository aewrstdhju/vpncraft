package com.vpncraft.data;

/**
 * The 11 Flex-card categories from the design doc's quest table, plus
 * {@link #UTILITY} for the two always-free apps (ZvonOk, HubGit), which
 * never get a story arc or a Flex card of their own.
 */
public enum AppCategory {
	VIDEO,
	MESSENGER,
	STORAGE_SYNC,
	PHOTO,
	SHORT_VIDEO,
	MICROBLOG_FORUM,
	SOCIAL_PORTFOLIO,
	MUSIC,
	WORK_EDUCATION,
	IDEA_BOARD,
	STREAM,
	UTILITY;

	/** Whether this category can have a Flex VPN card crafted for it. */
	public boolean isFlexEligible() {
		return this != UTILITY;
	}
}
