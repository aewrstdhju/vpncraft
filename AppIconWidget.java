package com.vpncraft.client.gui.widget;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import com.vpncraft.VpnCraft;
import com.vpncraft.data.AppDef;

/**
 * One icon button in the phone's 5x5 grid. A locked app renders at reduced
 * opacity (per the design doc: "иконка полупрозрачная") instead of being
 * hidden or disabled outright — clicking it still works, it just routes to
 * the "Доступ ограничен" screen instead of the app itself.
 */
public class AppIconWidget extends ButtonWidget {

	private final AppDef app;
	private final boolean unlocked;

	public AppIconWidget(int x, int y, int size, AppDef app, boolean unlocked, PressAction onPress) {
		super(x, y, size, size, Text.translatable(app.translationKey()), onPress, DEFAULT_NARRATION_SUPPLIER);
		this.app = app;
		this.unlocked = unlocked;
		setTooltip(Tooltip.of(Text.translatable(app.translationKey())));
	}

	public Identifier iconTexture() {
		return VpnCraft.id("textures/item/app_icon_" + app.id() + ".png");
	}

	@Override
	protected void renderWidget(DrawContext context, int mouseX, int mouseY, float delta) {
		int alpha = unlocked ? 0xFFFFFFFF : 0x80FFFFFF;
		context.drawTexture(net.minecraft.client.render.RenderLayer::getGuiTextured, iconTexture(),
				getX(), getY(), 0, 0, getWidth(), getHeight(), getWidth(), getHeight(), alpha);
	}
}
