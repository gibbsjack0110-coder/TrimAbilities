package com.gibbs.trimabilities;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class TrimConfig {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance()
        .getConfigDir().resolve("trimabilities.json");

    public static TrimConfig INSTANCE = new TrimConfig();

    public boolean showStartupTitle = true;

    public double ironKnockbackMultiplier = 0.85;
    public float quartzFireDamageMultiplier = 0.85f;
    public float resinFallDamageMultiplier = 0.75f;
    public float lapisXpMultiplier = 1.15f;
    public float diamondSaveChance = 0.10f;
    public float emeraldDiscountPercent = 0.10f;

    public Map<String, Boolean> enabledTrims = new LinkedHashMap<>();

    public TrimConfig() {
        enabledTrims.put("netherite", true);
        enabledTrims.put("redstone", true);
        enabledTrims.put("amethyst", true);
        enabledTrims.put("iron", true);
        enabledTrims.put("copper", true);
        enabledTrims.put("quartz", true);
        enabledTrims.put("resin", true);
        enabledTrims.put("lapis", true);
        enabledTrims.put("gold", true);
        enabledTrims.put("diamond", true);
        enabledTrims.put("emerald", true);
    }

    public boolean isEnabled(String trimName) {
        return enabledTrims.getOrDefault(trimName.toLowerCase(), true);
    }

    public static void load() {
        if (Files.exists(CONFIG_PATH)) {
            try {
                String json = Files.readString(CONFIG_PATH);
                TrimConfig loaded = GSON.fromJson(json, TrimConfig.class);
                if (loaded != null) {
                    INSTANCE = loaded;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        save();
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(CONFIG_PATH, GSON.toJson(INSTANCE));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}