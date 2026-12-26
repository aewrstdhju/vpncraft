package com.vpncraft.data;

/**
 * Static definition of one of the 23 in-game apps. This is data, not state:
 * per-player state (which slot currently unlocks it, if any) lives in
 * {@link PhoneState} instead.
 *
 * @param id             short lowercase identifier, used as the translation key suffix
 *                       and as the id stored in {@link VpnSlot}
 * @param displayName    the in-game app name (e.g. "MuTube")
 * @param category       which {@link AppCategory} / Flex card this app belongs to
 * @param freeByDefault  true only for ZvonOk and HubGit — always usable, no VPN needed
 * @param hasQuestLine   true if this app's category has the 3-step quest arc
 *                       (vodny / osnovnoy / masterskiy) described in the design doc
 */
public record AppDef(
		String id,
		String displayName,
		AppCategory category,
		boolean freeByDefault,
		boolean hasQuestLine
) {
	public String translationKey() {
		return "app.vpncraft." + id;
	}
}
