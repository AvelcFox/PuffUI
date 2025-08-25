package dev.puffui.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dev.puffui.PuffUI;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class ThemeConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public Map<String, GroupConfig> groups = new HashMap<>();
    public Map<String, ElementConfig> elements = new HashMap<>();

    public static ThemeConfig load(Path themeDir) {
        Path configFile = themeDir.resolve("theme.json");
        if (!configFile.toFile().exists()) {
            return new ThemeConfig(); // Return a default config if file doesn't exist
        }

        try (FileReader reader = new FileReader(configFile.toFile())) {
            return GSON.fromJson(reader, ThemeConfig.class);
        } catch (IOException e) {
            PuffUI.LOGGER.error("Failed to load theme config: " + configFile, e);
            return new ThemeConfig();
        }
    }

    public void save(Path themeDir) {
        Path configFile = themeDir.resolve("theme.json");
        try (FileWriter writer = new FileWriter(configFile.toFile())) {
            GSON.toJson(this, writer);
        } catch (IOException e) {
            PuffUI.LOGGER.error("Failed to save theme config: " + configFile, e);
        }
    }
}
