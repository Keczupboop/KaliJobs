package net.kali.kaliJobs.Managers;

import net.kali.kaliJobs.Configs.JobConfig;
import net.kali.kaliJobs.KaliJobs;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;

public class JobConfigManager {
    private KaliJobs plugin;

    public JobConfigManager(KaliJobs plugin) {
        this.plugin = plugin;
    }

    public JobConfig getConfig(String name) {
        File jobsFolder = new File(plugin.getDataFolder(), "jobs");
        File file = new File(jobsFolder, name);

        if (file.exists()) {
            FileConfiguration config = YamlConfiguration.loadConfiguration(file);

            return new JobConfig(name.replace(".yml", ""), config);
        }
        else {
            Bukkit.getLogger().severe("File " + name + " nie istnieje");
        }
        return null;
    }
}
