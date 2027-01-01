package net.fyoncle.citresewnfixes;

import java.io.IOException;
import java.nio.file.Files;
import java.util.Properties;

import org.slf4j.LoggerFactory;

import net.fabricmc.loader.api.FabricLoader;

public final class CITResewnFixesConfig {
    private static final Properties VALUES = new Properties();

    static {
        VALUES.setProperty("potionOptimization", "true");
        VALUES.setProperty("componentCache", "true");
        VALUES.setProperty("jsonOptimization", "true");

        var path = FabricLoader.getInstance().getConfigDir().resolve("citresewnfixes.properties");
        try {
            if (Files.exists(path)) {
                try (var input = Files.newInputStream(path)) {
                    VALUES.load(input);
                }
            } else {
                Files.createDirectories(path.getParent());
                try (var output = Files.newOutputStream(path)) {
                    VALUES.store(output, "CIT Resewn Fixes - restart required after changes");
                }
            }
        } catch (IOException | IllegalArgumentException e) {
            LoggerFactory.getLogger("citresewnfixes").warn("Could not load CIT Resewn Fixes config", e);
        }
    }

    public static final boolean POTION_OPTIMIZATION = enabled("potionOptimization");
    public static final boolean COMPONENT_CACHE = enabled("componentCache");
    public static final boolean JSON_OPTIMIZATION = enabled("jsonOptimization");

    private static boolean enabled(String key) {
        return Boolean.parseBoolean(VALUES.getProperty(key));
    }

    private CITResewnFixesConfig() {
    }
}