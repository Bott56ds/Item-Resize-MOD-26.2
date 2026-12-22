package com.bottmc.itemsize;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class ItemSize implements ClientModInitializer {
    public static float apple = 1.0f, totem = 1.0f, pop = 1.0f;
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("itemsize.properties");

    @Override
    public void onInitializeClient() {
        load();
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("itemsize", "main"));
        KeyMapping open = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.itemsize.open", InputConstants.Type.KEYSYM, InputConstants.KEY_N, category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (open.consumeClick()) client.gui.setScreen(new SizeScreen());
        });
    }

    private static void load() {
        if (!Files.exists(FILE)) return;
        try (var in = Files.newInputStream(FILE)) {
            Properties p = new Properties();
            p.load(in);
            apple = read(p, "apple", 1f);
            totem = read(p, "totem", 1f);
            pop = read(p, "pop", 2f);
        } catch (Exception ignored) {}
    }

    private static float read(Properties p, String key, float max) {
        try {
            float v = Float.parseFloat(p.getProperty(key, "1"));
            return v >= 0f && v <= max ? v : 1f;
        } catch (NumberFormatException e) {
            return 1f;
        }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("apple", Float.toString(apple));
        p.setProperty("totem", Float.toString(totem));
        p.setProperty("pop", Float.toString(pop));
        try (var out = Files.newOutputStream(FILE)) {
            p.store(out, "Item Size");
        } catch (Exception ignored) {}
    }
}
