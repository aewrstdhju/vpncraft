package com.vpncraft;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Identifier;

import com.vpncraft.data.PhoneState;
import com.vpncraft.event.PhoneTickHandler;
import com.vpncraft.item.ModItems;
import com.vpncraft.network.VpnNetworking;
import com.vpncraft.network.payload.BuyVpnCardPayload;
import com.vpncraft.network.payload.ConnectVpnPayload;
import com.vpncraft.quest.QuestCommand;

public class VpnCraft implements ModInitializer {

	public static final String MOD_ID = "vpncraft";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}

	/**
	 * Per-player phone state (SIM-coin balance, active VPN slots, phone tier,
	 * quest progress), stored as a vanilla Data Attachment — per the design
	 * doc's choice of "ванильные Data Attachments" over a third-party
	 * components library. Persisted to the player's NBT and auto-synced to
	 * that player's own client so the GUI can read it directly.
	 */
	public static final AttachmentType<PhoneState> PHONE_STATE = AttachmentRegistry.<PhoneState>builder()
			.persistent(PhoneState.CODEC)
			.initializer(PhoneState::createDefault)
			.syncWith(PacketCodecs.codec(PhoneState.CODEC), AttachmentRegistry.SyncTarget.OWNER)
			.buildAndRegister(id("phone_state"));

	@Override
	public void onInitialize() {
		ModItems.register();

		PayloadTypeRegistry.playC2S().register(BuyVpnCardPayload.ID, BuyVpnCardPayload.CODEC);
		PayloadTypeRegistry.playC2S().register(ConnectVpnPayload.ID, ConnectVpnPayload.CODEC);
		VpnNetworking.registerServerHandlers();

		PhoneTickHandler.register();

		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
				QuestCommand.register(dispatcher));

		LOGGER.info("VPNCraft initialized ({} apps registered)", com.vpncraft.data.AppRegistry.all().size());
	}
}
