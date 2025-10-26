package shroopy.tricksterclockring;

import dev.enjarai.trickster.Trickster;
import dev.enjarai.trickster.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroup;
import net.minecraft.registry.Registry;
import java.util.Arrays;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import shroopy.tricksterclockring.item.AutoSpellAccessory;

import static dev.enjarai.trickster.item.ModItems.WAND;

public class TricksterClockRing implements ModInitializer {
	public static final String MOD_ID = "trickster-clock-ring";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final AutoSpellAccessory CLOCK_RING = register("clock_ring", new AutoSpellAccessory());

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Initializing Trickster Clock Ring!");

		ItemGroupEvents.modifyEntriesEvent(RegistryKey.of(RegistryKeys.ITEM_GROUP, Identifier.of("trickster:trickster"))).register(content -> {
			content.add(CLOCK_RING);
		});

	}

	public static Identifier id(String... path) {
        return Identifier.of(MOD_ID, String.join("/", path));
    }

	private static <T extends Item> T register(String name, T item) {
        return Registry.register(Registries.ITEM, TricksterClockRing.id(name), item);
    }
}