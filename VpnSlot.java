package com.vpncraft.data;

import java.util.Optional;
import java.util.UUID;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

/**
 * One active VPN slot: which app it unlocks, which card type it came from,
 * and the absolute world time (as read from {@code World#getTime()}) at
 * which it expires.
 *
 * @param appId    {@link AppDef#id()} of the unlocked app
 * @param type     the VPN card type that opened this slot
 * @param endTime  absolute world tick at which the slot auto-expires
 * @param groupId  present only for {@link VpnType#GROUP} slots; the shared
 *                 group this slot's time is pooled under. Cross-player
 *                 sharing of group slots is not wired up in this scaffold —
 *                 see event/PhoneTickHandler for where that would plug in.
 */
public record VpnSlot(String appId, VpnType type, long endTime, Optional<UUID> groupId) {

	public static final Codec<VpnSlot> CODEC = RecordCodecBuilder.create(instance -> instance.group(
			Codec.STRING.fieldOf("app_id").forGetter(VpnSlot::appId),
			Codec.STRING.xmap(VpnType::valueOf, VpnType::name).fieldOf("vpn_type").forGetter(VpnSlot::type),
			Codec.LONG.fieldOf("end_time").forGetter(VpnSlot::endTime),
			Codec.STRING.xmap(UUID::fromString, UUID::toString).optionalFieldOf("group_id").forGetter(VpnSlot::groupId)
	).apply(instance, VpnSlot::new));

	public static VpnSlot create(String appId, VpnType type, long nowTicks) {
		return new VpnSlot(appId, type, nowTicks + type.durationTicks(), Optional.empty());
	}

	public boolean isExpired(long nowTicks) {
		return nowTicks >= endTime;
	}

	public long remainingTicks(long nowTicks) {
		return Math.max(0, endTime - nowTicks);
	}
}
