package niwer.dynamic_smoke_particles;

import java.nio.file.Path;

import niwer.dynamic_smoke_particles.config.Config;

public abstract class Engine {

	private static Config configuration;

	protected void init(Path path) {
		Config.setConfigPath(path);
		configuration = Config.loadConfig();
		configuration.saveConfig(); // Save the config to ensure that the config file is created if it doesn't exist
	}

    public static Config config() { return configuration; }
}
