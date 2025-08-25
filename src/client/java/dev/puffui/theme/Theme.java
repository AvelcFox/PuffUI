package dev.puffui.theme;

import java.nio.file.Path;
import java.util.Objects;

import dev.puffui.config.ThemeConfig;

public final class Theme {
    private final String name;
    private final Path path;
    private final ThemeConfig config;

    public Theme(String name, Path path) {
        this.name = name;
        this.path = path;
        this.config = ThemeConfig.load(path);
    }

    public String getName() {
        return name;
    }

    public Path getPath() {
        return path;
    }

    public ThemeConfig getConfig() {
        return config;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (Theme) obj;
        return Objects.equals(this.name, that.name) &&
                Objects.equals(this.path, that.path);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, path);
    }

    @Override
    public String toString() {
        return "Theme[" +
                "name=" + name + ", " +
                "path=" + path + ']';
    }
}
