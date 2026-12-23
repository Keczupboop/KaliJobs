package net.kali.kaliJobs.Managers;

import net.kali.kaliJobs.KaliJobs;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class CVManager {
    private KaliJobs plugin;

    private static List<String> entries;

    //Player -> (Entry -> Value)
    private static Map<UUID, Map<String, Integer>> cvs = new HashMap<>();

    public CVManager(KaliJobs plugin) {
        this.plugin = plugin;
    }

    public void reload() {
        CVManager.entries = plugin.getCvConfigManager().getCVEntries();
    }

    public static void increase(String key, Integer value, UUID uuid) {
        Player player = Bukkit.getPlayer(uuid);

        if (!entryExists(key)) {
            return;
        }

        cvs.compute(uuid, (uuidFromMap, cvEntry) -> {
            if (cvEntry == null) {
                Map<String, Integer> entry = new HashMap<>();
                entry.put(key, value);
                return entry;
            }

            cvEntry.merge(key, value, Integer::sum);
            return cvEntry;
        });

        player.sendMessage("Increased " + key + " by " + value);
        player.sendMessage("Nowa wartość " + key + ": " + cvs.get(uuid).get(key));
    }

    public static boolean entryExists(String entry) {
        return entries.contains(entry);
    }

    public static int get(UUID uuid, String key) {
        Map<String, Integer> innerMap = cvs.get(uuid);

        if (innerMap == null)
            return 0;

        return innerMap.getOrDefault(key, 0);
    }
}
