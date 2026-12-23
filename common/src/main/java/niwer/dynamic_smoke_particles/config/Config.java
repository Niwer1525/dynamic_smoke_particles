package niwer.dynamic_smoke_particles.config;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Path;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import niwer.dynamic_smoke_particles.Constants;

public class Config {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Config DEFAULT_CONFIG = new Config();
    private static final String CONFIG_FILE = Constants.MOD_ID+"_config.json";
    private static File configFile;

    private final byte version = 2; // Version of the config file. If the version is different from the current version, the config file will be reset to default values.

    private boolean enabled = true;
    private PerformanceProfile performanceProfile = PerformanceProfile.SMART;
    private int signalLifetime = 280;
    private int normalLifetime = 80;

    private Config() {}

    public int signalLifetime() { return signalLifetime; }

    public void setSignalLifetime(int lifetime) { this.signalLifetime = lifetime; }

    public int normalLifetime() { return normalLifetime; }

    public void setNormalLifetime(int lifetime) { this.normalLifetime = lifetime; }

    public PerformanceProfile performanceProfile() { return performanceProfile; }

    public void setPerformanceProfile(PerformanceProfile performanceProfile) { this.performanceProfile = performanceProfile; }

    public boolean isEnabled() { return enabled; }

    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    /**
     * Loads the configuration from the config file. If the file does not exist, it will be created with the default configuration.
     * 
     * @return The loaded configuration.
     */
    public static Config loadConfig() {
        if(configFile == null) throw new IllegalStateException("Config file path is not set. Call Config.setConfigPath(Path) before loading the config.");
        if(!configFile.exists()) return DEFAULT_CONFIG.saveConfig(); // Save the default config to ensure that the config file is created if it doesn't exist

        try(var reader = new FileReader(configFile)) {
            final Config config = GSON.fromJson(reader, Config.class);

            /* Check if the config file is outdated */
            if(config.version != DEFAULT_CONFIG.version) {
                System.out.println("Config file version is outdated. Resetting to default values.");
                return DEFAULT_CONFIG.saveConfig(); // Save the default config to ensure that the config file is created if it doesn't exist
            }

            return config;
        } catch (Exception e) {
            e.printStackTrace();
            return DEFAULT_CONFIG.saveConfig(); // Save the default config to ensure that the config file is created if it doesn't exist
        }
    }

    /**
     * Saves the current configuration to the config file. If the file does not exist, it will be created.
     */
    public Config saveConfig() {
        try(var writer = new FileWriter(configFile)) {
            GSON.toJson(this, writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public static void setConfigPath(Path path) {
        configFile = new File(path.toString(), CONFIG_FILE);

        /* If the file does not exist */
        if(!configFile.exists()) {
            try {
                configFile.getParentFile().mkdirs();
                configFile.createNewFile();
                DEFAULT_CONFIG.saveConfig();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
