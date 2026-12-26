package com.vpncraft.network.payload;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

import com.vpncraft.VpnCraft;

/**
 * C2S: "spend SIM-coins from the Терминал оплаты / phone UI to craft one VPN
 * card into the player's inventory." Not the same as connecting a slot
 * (that's {@link ConnectVpnPayload}) — buying a card and using it on an app
 * are separate steps per the design doc ("при использовании в PhoneScreen
 * открывает слот").
 */
public record BuyVpnCardPayload(String vpnTypeName, boolean flex, String categoryName) implements CustomPayload {

	public static final CustomPayload.Id<BuyVpnCardPayload> ID =
			new CustomPayload.Id<>(Identifier.of(VpnCraft.MOD_ID, "buy_vpn_card"));

	public static final PacketCodec<RegistryByteBuf, BuyVpnCardPayload> CODEC = PacketCodec.tuple(
			PacketCodecs.STRING, BuyVpnCardPayload::vpnTypeName,
			PacketCodec.of((value, buf) -> buf.writeBoolean(value), buf -> buf.readBoolean()), BuyVpnCardPayload::flex,
			PacketCodecs.STRING, BuyVpnCardPayload::categoryName,
			BuyVpnCardPayload::new
	);

	@Override
	public CustomPayload.Id<? extends CustomPayload> getId() {
		return ID;
	}
}
