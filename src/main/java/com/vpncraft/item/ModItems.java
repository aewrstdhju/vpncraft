package com.vpncraft.item;

import java.util.Optional;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.text.Text;

import com.vpncraft.VpnCraft;
import com.vpncraft.data.AppCategory;
import com.vpncraft.data.VpnType;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/**
 * Registers the smartphone item and one VpnCardItem per (VpnType) for base
 * cards, plus one per (VpnType, AppCategory) for Flex cards on every
 * Flex-eligible category — Standard/Premium/Group Flex cards only, matching
 * the design doc ("Flex-карты... стоят на 20% дешевле стандартной карты
 * той же длительности"); Trial has no Flex variant since it's the
 * always-available baseline, not something worth narrowing.
 */
public final class ModItems {

	private static final Map<VpnType, Item> BASE_CARDS = new EnumMap<>(VpnType.class);
	private static final Map<VpnType, Map<AppCategory, Item>> FLEX_CARDS = new EnumMap<>(VpnType.class);

	public static Item SMARTPHONE;

	private ModItems() {
	}

	private static Item register(String path, Item item) {
		return Registry.register(Registries.ITEM, VpnCraft.id(path), item);
	}

	public static void register() {
		SMARTPHONE = register("smartphone", new PhoneItem(new Item.Settings().maxCount(1)));

		for (VpnType type : VpnType.values()) {
			String baseName = "vpn_card_" + type.name().toLowerCase();
			Item baseCard = register(baseName, new VpnCardItem(new Item.Settings(), type, Optional.empty()));
			BASE_CARDS.put(type, baseCard);

			if (type != VpnType.TRIAL) {
				Map<AppCategory, Item> flexForType = new EnumMap<>(AppCategory.class);
				for (AppCategory category : AppCategory.values()) {
					if (!category.isFlexEligible()) {
						continue;
					}
					String flexName = "vpn_flex_" + type.name().toLowerCase() + "_" + category.name().toLowerCase();
					Item flexCard = register(flexName, new VpnCardItem(new Item.Settings(), type, Optional.of(category)));
					flexForType.put(category, flexCard);
				}
				FLEX_CARDS.put(type, flexForType);
			}
		}

		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
			entries.add(SMARTPHONE);
			BASE_CARDS.values().forEach(entries::add);
			FLEX_CARDS.values().forEach(map -> map.values().forEach(entries::add));
		});
	}

	public static Item baseCard(VpnType type) {
		return BASE_CARDS.get(type);
	}

	public static Item flexCard(VpnType type, AppCategory category) {
		Map<AppCategory, Item> forType = FLEX_CARDS.get(type);
		return forType == null ? null : forType.get(category);
	}
}
