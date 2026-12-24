package net.kali.kaliJobs.Configs;

import net.kali.kaliJobs.Data.InfoSign;
import net.kali.kaliJobs.Data.JobsGuiInfo;
import net.kali.kaliJobs.Data.NpcInfo;
import net.kali.kaliJobs.FancyNPCs.DialogAction;
import net.kali.kaliJobs.FancyNPCs.DialogRecord;
import net.kali.kaliJobs.KaliJobs;
import net.kali.kaliJobs.Utils.DialogUtils;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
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
        List<DialogRecord> dialog = new ArrayList<>();

        for (Map<?, ?> entry : config.getMapList(path)) {
            int ticks = (int) entry.get("ticks");
            String rawAction = String.valueOf(entry.get("action"));

            DialogAction action = DialogUtils.parseAction(rawAction);
            if (action == null) {
                Bukkit.getLogger().severe("Akcja " + rawAction + " nie istnieje! Config: config.yml Ścieżka do dialogu: " + path);
                continue;
            }

            dialog.add(new DialogRecord(ticks, action));
        }

        return dialog;
    }

    public NpcInfo getNpcInfo() {
        ConfigurationSection npcSection = config.getConfigurationSection("FancyNPCs");

        return new NpcInfo(
                npcSection.getString("action-name"),
                DialogUtils.getDialogFromConfig(config, "FancyNPCs.dialog", "config.yml")
        );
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
