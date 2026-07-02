package com.example.fpsmenumod;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * FPS Menu Mod ayarlari. config/fpsmenumod.json dosyasinda saklanir.
 * Fabric API bulunmasa da calisir cunku sadece dosya IO kullanir.
 */
public class FpsConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = Path.of("config", "fpsmenumod.json");

    public boolean disableClouds = true;
    public boolean disableFog = true;
    public boolean minimalParticles = true;
    public boolean disableEntityShadows = true;
    public boolean disableAmbientOcclusion = false;
    public int renderDistance = 8;
    public int maxFps = 120;
    public boolean vsync = false;

    private static FpsConfig instance;

    public static FpsConfig get() {
        if (instance == null) {
            instance = load();
        }
        return instance;
    }

    private static FpsConfig load() {
        if (Files.exists(CONFIG_PATH)) {
            try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
                FpsConfig cfg = GSON.fromJson(reader, FpsConfig.class);
                if (cfg != null) {
                    return cfg;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        FpsConfig cfg = new FpsConfig();
        cfg.save();
        return cfg;
    }

    public void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                GSON.toJson(this, writer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
