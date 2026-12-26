package com.vpncraft.data;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

import static com.vpncraft.data.AppCategory.*;

/**
 * The reference list of all 23 in-game apps, as laid out in the design doc's
 * table. Not a Fabric registry (these aren't game objects Minecraft needs to
 * know about) — just a simple lookup table, in display order, that the GUI
 * and the quest/VPN logic both read from.
 */
public final class AppRegistry {

	private static final Map<String, AppDef> APPS = new LinkedHashMap<>();

	private AppRegistry() {
	}

	private static AppDef register(String id, String name, AppCategory category, boolean free, boolean questLine) {
		AppDef def = new AppDef(id, name, category, free, questLine);
		APPS.put(id, def);
		return def;
	}

	// Blocked apps (21) — grouped by category, matching the design doc's quest table.
	public static final AppDef MUTUBE = register("mutube", "MuTube", VIDEO, false, true);
	public static final AppDef FLICKNET = register("flicknet", "FlickNet", VIDEO, false, true);

	public static final AppDef TELEGA = register("telega", "Telega", MESSENGER, false, true);
	public static final AppDef VATSAPP = register("vatsapp", "VatsApp", MESSENGER, false, true);
	public static final AppDef VIBOROK = register("viborok", "ViborOk", MESSENGER, false, true);
	public static final AppDef SIGNULL = register("signull", "SigNull", MESSENGER, false, true);

	public static final AppDef OBLAKOBOX = register("oblakobox", "ОблакоBox", STORAGE_SYNC, false, true);
	public static final AppDef DRIVEBOX = register("drivebox", "DriveBox", STORAGE_SYNC, false, true);

	public static final AppDef INSTAGRUST = register("instagrust", "InstaGrust", PHOTO, false, true);
	public static final AppDef SNAPGHOST = register("snapghost", "SnapGhost", PHOTO, false, true);

	public static final AppDef TOPTOK = register("toptok", "TopTok", SHORT_VIDEO, false, true);

	public static final AppDef CHIRPER = register("chirper", "Chirper", MICROBLOG_FORUM, false, true);
	public static final AppDef THREADIT = register("threadit", "Threadit", MICROBLOG_FORUM, false, true);
	public static final AppDef SREDAREAD = register("sredaread", "SredaRead", MICROBLOG_FORUM, false, true);

	public static final AppDef FACEBLOK = register("faceblok", "FaceBlok", SOCIAL_PORTFOLIO, false, true);
	public static final AppDef BEHANSBOX = register("behansbox", "BehansBox", SOCIAL_PORTFOLIO, false, true);

	public static final AppDef ZVUKIFY = register("zvukify", "Zvukify", MUSIC, false, true);

	public static final AppDef RABOTIN = register("rabotin", "RabotIn", WORK_EDUCATION, false, true);
	public static final AppDef KURSOGO = register("kursogo", "KursoGo", WORK_EDUCATION, false, true);

	public static final AppDef PINBOARD = register("pinboard", "PinBoard", IDEA_BOARD, false, true);

	public static final AppDef STREAMIT = register("streamit", "StreamIt", STREAM, false, true);

	// Always-free apps (2) — utilities, no quest line, no Flex card.
	public static final AppDef ZVONOK = register("zvonok", "ZvonOk", UTILITY, true, false);
	public static final AppDef HUBGIT = register("hubgit", "HubGit", UTILITY, true, false);

	public static AppDef byId(String id) {
		AppDef def = APPS.get(id);
		if (def == null) {
			throw new IllegalArgumentException("Unknown app id: " + id);
		}
		return def;
	}

	public static Collection<AppDef> all() {
		return APPS.values();
	}

	public static Collection<AppDef> inCategory(AppCategory category) {
		return APPS.values().stream().filter(a -> a.category() == category).toList();
	}
}
