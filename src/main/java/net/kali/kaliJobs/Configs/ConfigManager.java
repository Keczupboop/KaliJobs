package net.kali.kaliJobs.Configs;

import net.kali.kaliJobs.Data.InfoSign;
import net.kali.kaliJobs.Data.JobsGuiInfo;
import net.kali.kaliJobs.FancyNPCs.DialogRecord;
import net.kali.kaliJobs.KaliJobs;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.*;

public class ConfigManager {
    private final KaliJobs plugin;
    private static FileConfiguration config;

    public ConfigManager(KaliJobs plugin) {
        this.plugin = plugin;
    }

    public void reload() {
        plugin.saveDefaultConfig();
        plugin.reloadConfig();

        config = plugin.getConfig();
    }

    public String getNpcName(String path) {
        String fixedPath = path + ".npc-name";
        return config.getString(fixedPath, "error");
    }

    public List<DialogRecord> getDialog(String path) {
        String fixedPath = path + ".dialog";
        ConfigurationSection dialogSection = config.getConfigurationSection(fixedPath);
        List<DialogRecord> dialog = new ArrayList<>();

        for (Map<?, ?> entry : config.getMapList(fixedPath)) {
            int ticks = (int) entry.get("ticks");
            String message = String.valueOf(entry.get("message"));

            dialog.add(new DialogRecord(ticks, message));
        }

        return dialog;
    }

    public InfoSign getInfoSign(String path) {
        ConfigurationSection signSection = config.getConfigurationSection(path).getConfigurationSection("info-sign");

        List<Component> lore = new ArrayList<>();
        signSection.getStringList("lore").forEach(l -> lore.add(MiniMessage.miniMessage().deserialize(l).decoration(TextDecoration.ITALIC, false)));
        return new InfoSign(Material.valueOf(signSection.getString("material")),
                MiniMessage.miniMessage().deserialize(signSection.getString("display-name")).decoration(TextDecoration.ITALIC, false),
                lore);
    }

    public JobsGuiInfo getJobsGuiInfo() {
        ConfigurationSection guiSection = config.getConfigurationSection("GUI");

        Map<String, JobConfig> jobConfigs = new HashMap<>();

        ConfigurationSection itemsSection = guiSection.getConfigurationSection("items");
        for (String key : itemsSection.getKeys(false)) {
            jobConfigs.put(key, plugin.getJobConfigManager().getConfig(itemsSection.getString(key)));
        }

        JobsGuiInfo jobsGuiInfo = new JobsGuiInfo(
                getInfoSign("GUI"),
                MiniMessage.miniMessage().deserialize(guiSection.getString("title")),
                jobConfigs
            );

        jobsGuiInfo.format(guiSection.getStringList("structure").toArray(new String[0]));
        return jobsGuiInfo;
    }
}
