package com.vpncraft.data;

/**
 * The four VPN card tiers from the design doc's balance table. Duration is in
 * ticks (20 ticks = 1 real second = the usual "game minute" unit used in the
 * doc, i.e. durationMinutes * 20 * 60).
 */
public enum VpnType {
	/** 10 coins, 5 min, high chance of an early random disconnect. */
	TRIAL(10, 5, 0.25f, false),
	/** 30 coins, 20 min, stable. */
	STANDARD(30, 20, 0f, false),
	/** 80 coins, 60 min, immune to the random early-disconnect roll. */
	PREMIUM(80, 60, 0f, false),
	/** 50 coins per slot, 20 min, shared by up to 4 players on one app. */
	GROUP(50, 20, 0f, true);

	private final int priceSimCoins;
	private final int durationMinutes;
	private final float earlyDisconnectChance;
	private final boolean isGroup;

	VpnType(int priceSimCoins, int durationMinutes, float earlyDisconnectChance, boolean isGroup) {
		this.priceSimCoins = priceSimCoins;
		this.durationMinutes = durationMinutes;
		this.earlyDisconnectChance = earlyDisconnectChance;
		this.isGroup = isGroup;
	}

	public int priceSimCoins() {
		return priceSimCoins;
	}

	/** A Flex card of this type costs 20% less (design doc: "на 20% дешевле"). */
	public int flexPriceSimCoins() {
		return Math.round(priceSimCoins * 0.8f);
	}

	public long durationTicks() {
		return durationMinutes * 60L * 20L;
	}

	public float earlyDisconnectChance() {
		return earlyDisconnectChance;
	}

	public boolean isGroup() {
		return isGroup;
	}
}
