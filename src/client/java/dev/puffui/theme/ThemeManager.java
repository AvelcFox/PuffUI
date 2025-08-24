package dev.puffui.theme;

import dev.puffui.PuffUI;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ThemeManager {
    private final Path themesDir;
    private final List<Theme> themes = new ArrayList<>();
    private Theme currentTheme;

    public ThemeManager() {
        this.themesDir = FabricLoader.getInstance().getGameDir().resolve("puffui");
    }

    public void discoverThemes() {
        themes.clear();
        if (!Files.exists(themesDir)) {
            try {
                Files.createDirectories(themesDir);
                PuffUI.LOGGER.info("Created themes directory at: " + themesDir);
            } catch (IOException e) {
                PuffUI.LOGGER.error("Failed to create themes directory", e);
                return;
            }
        }

        // Create a default theme if the directory is empty
        try {
            if (Files.list(themesDir).count() == 0) {
                Path defaultThemeDir = themesDir.resolve("default");
                Files.createDirectories(defaultThemeDir);
                PuffUI.LOGGER.info("Created default theme directory.");
            }
        } catch (IOException e) {
            PuffUI.LOGGER.error("Failed to create default theme", e);
        }


        try {
            List<Path> themeDirs = Files.list(themesDir)
                    .filter(Files::isDirectory)
                    .collect(Collectors.toList());

            for (Path themeDir : themeDirs) {
                String themeName = themeDir.getFileName().toString();
                Theme theme = new Theme(themeName, themeDir);
                themes.add(theme);
                PuffUI.LOGGER.info("Discovered theme: " + themeName);
            }

            if (!themes.isEmpty()) {
                currentTheme = themes.get(0); // Set first discovered theme as current
            }

        } catch (IOException e) {
            PuffUI.LOGGER.error("Failed to discover themes", e);
        }
    }

    public List<Theme> getThemes() {
        return Collections.unmodifiableList(themes);
    }

    public Theme getCurrentTheme() {
        return currentTheme;
    }

    public void setCurrentTheme(Theme theme) {
        if (themes.contains(theme)) {
            this.currentTheme = theme;
            PuffUI.LOGGER.info("Set current theme to: " + theme.getName());
        } else {
            PuffUI.LOGGER.warn("Attempted to set an unknown theme: " + theme.getName());
        }
    }
}
