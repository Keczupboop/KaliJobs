package net.kali.kaliJobs.Configs;

import net.kali.kaliJobs.KaliJobs;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.List;

public class CVConfigManager {
    private final KaliJobs plugin;
    private File file;
    private static FileConfiguration config;

    public CVConfigManager(KaliJobs plugin) {
        this.plugin = plugin;
    }

    public void reload() {
        this.file = new File(plugin.getDataFolder(), "cv.yml");
        if (!file.exists()) {
            plugin.saveResource("cv.yml", false);
        }
        CVConfigManager.config = YamlConfiguration.loadConfiguration(file);
    }

    public List<String> getCVEntries() {
        return config.getStringList("entries");
    }
}
