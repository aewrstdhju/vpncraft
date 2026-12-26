package com.vpncraft.event;

import java.util.List;
import java.util.Random;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.network.ServerPlayerEntity;

import com.vpncraft.VpnCraft;
import com.vpncraft.data.PhoneState;
import com.vpncraft.data.VpnSlot;

/**
 * Per-player tick handler: expires VPN slots whose timer ran out, and rolls
 * the Trial card's random early-disconnect chance once per slot per second
 * (every 20 ticks — rolling every tick would make a 25% chance ~ guaranteed
 * to fire within the first game-second of a 5-minute Trial card).
 *
 * The design doc's optional "suspicious activity" risk (penalty for
 * frequently switching apps) is not implemented here — it would read as a
 * rolling counter of recent slot creations per player and is left as a
 * follow-up once the base loop is confirmed fun.
 */
public final class PhoneTickHandler {

	private static final Random RANDOM = new Random();
	private static final int DISCONNECT_ROLL_INTERVAL_TICKS = 20;

	private PhoneTickHandler() {
	}

	public static void register() {
		ServerTickEvents.END_SERVER_TICK.register(server -> {
			long now = server.getOverworld() != null ? server.getOverworld().getTime() : server.getTicks();
			boolean rollEarlyDisconnect = now % DISCONNECT_ROLL_INTERVAL_TICKS == 0;

			for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
				PhoneState state = player.getAttachedOrCreate(VpnCraft.PHONE_STATE);
				boolean changed = false;

				List<String> expiredByTimer = state.tickExpire(now);
				if (!expiredByTimer.isEmpty()) {
					changed = true;
				}

				if (rollEarlyDisconnect) {
					var it = state.slots().iterator();
					while (it.hasNext()) {
						VpnSlot slot = it.next();
						if (slot.type().earlyDisconnectChance() > 0
								&& RANDOM.nextFloat() < slot.type().earlyDisconnectChance() / 60f) {
							// chance is expressed "per minute of play"; spread evenly across
							// the per-second rolls so a 25% Trial chance isn't front-loaded
							it.remove();
							changed = true;
						}
					}
				}

				if (changed) {
					player.setAttached(VpnCraft.PHONE_STATE, state);
				}
			}
		});
	}
}
