package com.vpncraft.client.gui;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import com.vpncraft.VpnCraft;
import com.vpncraft.data.AppDef;
import com.vpncraft.data.AppRegistry;
import com.vpncraft.data.PhoneState;
import com.vpncraft.client.gui.app.*;

/**
 * Main OS screen: 5x5 icon grid (23 apps + mail + settings), battery
 * indicator in a corner, active-VPN-slot indicator along the top — per the
 * design doc's "Главный экран" section. Does not pause the game and darkens
 * the background only slightly (renderBackground below, not a full
 * vignette), matching "не ставит на паузу, фон слегка затемнён".
 */
public class PhoneScreen extends Screen {

	private static final Identifier BACKGROUND = VpnCraft.id("textures/gui/phone_background.png");
	private static final int GRID_COLUMNS = 5;
	private static final int GRID_ROWS = 5;
	private static final int ICON_SIZE = 24;
	private static final int ICON_PADDING = 6;
	private static final int PHONE_WIDTH = GRID_COLUMNS * (ICON_SIZE + ICON_PADDING) + ICON_PADDING;
	private static final int PHONE_HEIGHT = GRID_ROWS * (ICON_SIZE + ICON_PADDING) + ICON_PADDING + 40; // +40: status bar

	private final List<AppIconWidget> iconWidgets = new ArrayList<>();

	public PhoneScreen() {
		super(Text.translatable("gui.vpncraft.phone_title"));
	}

	@Override
	protected void init() {
		super.init();
		iconWidgets.clear();

		int originX = (width - PHONE_WIDTH) / 2;
		int originY = (height - PHONE_HEIGHT) / 2 + 40; // leave room for the status bar

		List<AppDef> apps = new ArrayList<>(AppRegistry.all());
		// Grid holds 23 apps + mail + settings = 25 slots exactly (5x5).
		int index = 0;
		for (int row = 0; row < GRID_ROWS; row++) {
			for (int col = 0; col < GRID_COLUMNS; col++) {
				int x = originX + ICON_PADDING + col * (ICON_SIZE + ICON_PADDING);
				int y = originY + ICON_PADDING + row * (ICON_SIZE + ICON_PADDING);

				if (index < apps.size()) {
					AppDef app = apps.get(index);
					addAppIcon(app, x, y);
				} else if (index == apps.size()) {
					addSystemIcon(x, y, Text.translatable("gui.vpncraft.mail"), this::openMail);
				} else {
					addSystemIcon(x, y, Text.translatable("gui.vpncraft.settings"), this::openSettings);
				}
				index++;
			}
		}
	}

	private void addAppIcon(AppDef app, int x, int y) {
		PhoneState state = clientPhoneState();
		boolean unlocked = state == null || state.isAppUnlocked(app, clientWorldTime());

		AppIconWidget widget = new AppIconWidget(x, y, ICON_SIZE, app, unlocked, button -> {
			if (unlocked) {
				openApp(app);
			} else {
				MinecraftClient.getInstance().setScreen(new LockedAppScreen(this, app));
			}
		});
		iconWidgets.add(widget);
		addDrawableChild(widget);
	}

	private void addSystemIcon(int x, int y, Text label, Runnable action) {
		addDrawableChild(ButtonWidget.builder(label, b -> action.run())
				.dimensions(x, y, ICON_SIZE, ICON_SIZE)
				.build());
	}

	private void openApp(AppDef app) {
		// Every one of the 23 apps now has its own demo-feed screen (see
		// client/gui/app/*Screen.java). PlaceholderAppScreen stays as the fallback
		// for any future app added to AppRegistry without a screen yet.
		Screen target = switch (app.id()) {
			case "mutube" -> new MuTubeScreen(this);
			case "flicknet" -> new FlickNetScreen(this);
			case "telega" -> new TelegaScreen(this);
			case "vatsapp" -> new VatsAppScreen(this);
			case "viborok" -> new ViborOkScreen(this);
			case "signull" -> new SigNullScreen(this);
			case "oblakobox" -> new OblakoBoxScreen(this);
			case "drivebox" -> new DriveBoxScreen(this);
			case "instagrust" -> new InstaGrustScreen(this);
			case "snapghost" -> new SnapGhostScreen(this);
			case "toptok" -> new TopTokScreen(this);
			case "chirper" -> new ChirperScreen(this);
			case "threadit" -> new ThreaditScreen(this);
			case "sredaread" -> new SredaReadScreen(this);
			case "faceblok" -> new FaceBlokScreen(this);
			case "behansbox" -> new BehansBoxScreen(this);
			case "zvukify" -> new ZvukifyScreen(this);
			case "rabotin" -> new RabotInScreen(this);
			case "kursogo" -> new KursoGoScreen(this);
			case "pinboard" -> new PinBoardScreen(this);
			case "streamit" -> new StreamItScreen(this);
			case "zvonok" -> new ZvonOkScreen(this);
			case "hubgit" -> new HubGitScreen(this);
			default -> new PlaceholderAppScreen(this, app);
		};
		MinecraftClient.getInstance().setScreen(target);
	}

	private void openMail() {
		MinecraftClient.getInstance().setScreen(new MailScreen(this));
	}

	private void openSettings() {
		// Settings screen is out of scope for this scaffold.
	}

	private PhoneState clientPhoneState() {
		var player = MinecraftClient.getInstance().player;
		return player == null ? null : player.getAttached(VpnCraft.PHONE_STATE);
	}

	private long clientWorldTime() {
		var world = MinecraftClient.getInstance().world;
		return world == null ? 0 : world.getTime();
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		// Slight darken instead of the vanilla full-black pause-menu vignette.
		context.fill(0, 0, width, height, 0x60000000);
		super.render(context, mouseX, mouseY, delta);
		renderStatusBar(context);
	}

	private void renderStatusBar(DrawContext context) {
		PhoneState state = clientPhoneState();
		int barY = (height - PHONE_HEIGHT) / 2 + 8;
		int barX = (width - PHONE_WIDTH) / 2 + ICON_PADDING;

		String battery = Text.translatable("gui.vpncraft.battery", 100).getString(); // battery value wired up separately
		context.drawText(textRenderer, battery, barX, barY, 0xFFFFFF, true);

		if (state != null && !state.slots().isEmpty()) {
			long now = clientWorldTime();
			var slot = state.slots().get(0);
			long secondsLeft = slot.remainingTicks(now) / 20;
			String vpnStatus = Text.translatable("gui.vpncraft.active_vpn", slot.appId(), secondsLeft).getString();
			context.drawText(textRenderer, vpnStatus, barX, barY + 12, 0x55FF55, true);
		}

		String coins = Text.translatable("gui.vpncraft.sim_coins", state == null ? 0 : state.simCoins()).getString();
		int coinsWidth = textRenderer.getWidth(coins);
		context.drawText(textRenderer, coins, barX + PHONE_WIDTH - ICON_PADDING * 2 - coinsWidth, barY, 0xFFD700, true);
	}

	@Override
	public boolean shouldPause() {
		return false;
	}
}
