package com.vpncraft.network.payload;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

import com.vpncraft.VpnCraft;

/**
 * C2S: "consume the VPN card currently held/selected and open a slot for
 * {@code appId}." Sent when the player taps "Подключить VPN" on a locked
 * app's screen and picks a card from their inventory (base card) or when a
 * Flex card is used (appId must then be in that card's category — validated
 * server-side in VpnNetworking, never trust the client's choice).
 *
 * @param inventorySlot the player's inventory slot holding the VpnCardItem to consume
 * @param appId         {@link com.vpncraft.data.AppDef#id()} to unlock
 */
public record ConnectVpnPayload(int inventorySlot, String appId) implements CustomPayload {

	public static final CustomPayload.Id<ConnectVpnPayload> ID =
			new CustomPayload.Id<>(Identifier.of(VpnCraft.MOD_ID, "connect_vpn"));

	public static final PacketCodec<RegistryByteBuf, ConnectVpnPayload> CODEC = PacketCodec.tuple(
			PacketCodecs.VAR_INT, ConnectVpnPayload::inventorySlot,
			PacketCodecs.STRING, ConnectVpnPayload::appId,
			ConnectVpnPayload::new
	);

	@Override
	public CustomPayload.Id<? extends CustomPayload> getId() {
		return ID;
	}
}
