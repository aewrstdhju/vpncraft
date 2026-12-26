package com.vpncraft.data;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

/**
 * Per-player phone state: SIM-coin balance, active VPN slots, phone tier
 * (1 = single slot, 2 = dual slot upgrade) and category quest progress
 * (0 = not started, 1 = intro done, 2 = main done, 3 = master done — this is
 * what Flex/cheaper-card recipes gate on, per the design doc's quest table).
 *
 * This is a plain mutable holder stored in a vanilla Data Attachment (see
 * {@code VpnCraft#PHONE_STATE} in the main mod class), not a Minecraft
 * registry object — one instance lives on each PlayerEntity.
 */
public final class PhoneState {

	/** {@code Map<AppCategory, Integer>}, stored as a plain string-keyed map (category name -> stage). */
	private static final Codec<Map<AppCategory, Integer>> QUEST_PROGRESS_CODEC =
			Codec.unboundedMap(Codec.STRING, Codec.INT).xmap(
					stringMap -> {
						Map<AppCategory, Integer> result = new EnumMap<>(AppCategory.class);
						stringMap.forEach((key, value) -> result.put(AppCategory.valueOf(key), value));
						return result;
					},
					categoryMap -> {
						Map<String, Integer> result = new java.util.HashMap<>();
						categoryMap.forEach((key, value) -> result.put(key.name(), value));
						return result;
					}
			);

	public static final Codec<PhoneState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
			Codec.INT.fieldOf("sim_coins").orElse(0).forGetter(PhoneState::simCoins),
			VpnSlot.CODEC.listOf().fieldOf("slots").orElse(List.of()).forGetter(PhoneState::slots),
			Codec.INT.fieldOf("phone_tier").orElse(1).forGetter(PhoneState::phoneTier),
			QUEST_PROGRESS_CODEC.fieldOf("quest_progress").orElse(Map.of()).forGetter(PhoneState::questProgressView)
	).apply(instance, (coins, slots, tier, questProgress) ->
			new PhoneState(coins, new ArrayList<>(slots), tier, questProgress)));

	private int simCoins;
	private final List<VpnSlot> slots;
	private int phoneTier;
	private final Map<AppCategory, Integer> questProgress;

	public PhoneState(int simCoins, List<VpnSlot> slots, int phoneTier, Map<AppCategory, Integer> questProgress) {
		this.simCoins = simCoins;
		this.slots = new ArrayList<>(slots);
		this.phoneTier = phoneTier;
		// EnumMap's Map-copy constructor throws IllegalArgumentException for a
		// plain (non-EnumMap) *empty* map, since it can't infer the key type from
		// an empty keySet — which is exactly what Codec "orElse" defaults (e.g.
		// Map.of()) hand us when a player's quest_progress field is absent. Build
		// the EnumMap via the Class constructor instead, which is empty-safe.
		this.questProgress = new EnumMap<>(AppCategory.class);
		this.questProgress.putAll(questProgress);
	}

	public static PhoneState createDefault() {
		return new PhoneState(0, new ArrayList<>(), 1, new EnumMap<>(AppCategory.class));
	}

	public int simCoins() {
		return simCoins;
	}

	public void addSimCoins(int amount) {
		this.simCoins = Math.max(0, this.simCoins + amount);
	}

	public boolean spendSimCoins(int amount) {
		if (simCoins < amount) {
			return false;
		}
		simCoins -= amount;
		return true;
	}

	public List<VpnSlot> slots() {
		return slots;
	}

	public int maxSlots() {
		return phoneTier >= 2 ? 2 : 1;
	}

	public boolean hasFreeSlot() {
		return slots.size() < maxSlots();
	}

	public int phoneTier() {
		return phoneTier;
	}

	public void setPhoneTier(int phoneTier) {
		this.phoneTier = phoneTier;
	}

	public Map<AppCategory, Integer> questProgressView() {
		return questProgress;
	}

	public int questProgress(AppCategory category) {
		return questProgress.getOrDefault(category, 0);
	}

	public void setQuestProgress(AppCategory category, int stage) {
		questProgress.put(category, Math.max(questProgress(category), stage));
	}

	/** Standard and Premium cards unlock after the category's intro/main quest. */
	public boolean isUnlocked(VpnType type, AppCategory category) {
		return switch (type) {
			case TRIAL -> true;
			case STANDARD -> questProgress(category) >= 1;
			case PREMIUM -> questProgress(category) >= 2;
			case GROUP -> questProgress(category) >= 3;
		};
	}

	/** Whether the app behind {@code def} is currently reachable without spending a slot. */
	public boolean isAppUnlocked(AppDef def, long nowTicks) {
		if (def.freeByDefault()) {
			return true;
		}
		return slots.stream().anyMatch(s -> s.appId().equals(def.id()) && !s.isExpired(nowTicks));
	}

	/** Removes expired slots; returns the app ids that just expired, for client feedback. */
	public List<String> tickExpire(long nowTicks) {
		List<String> expired = new ArrayList<>();
		slots.removeIf(slot -> {
			if (slot.isExpired(nowTicks)) {
				expired.add(slot.appId());
				return true;
			}
			return false;
		});
		return expired;
	}
}
