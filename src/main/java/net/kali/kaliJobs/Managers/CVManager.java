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

    private static List<String> keys;

    //Player -> (Entry -> Value)
    private static Map<UUID, Map<String, Integer>> cvs = new HashMap<>();

    public CVManager(KaliJobs plugin) {
        this.plugin = plugin;
    }

    public void reload() {
        CVManager.keys = plugin.getCvConfigManager().getCVEntries();
    }

    public static void increase(String key, Integer value, UUID uuid) {
        Player player = Bukkit.getPlayer(uuid);

        if (!keyExists(key)) {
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

    public static void decrease(String key, Integer value, UUID uuid) {
        Player player = Bukkit.getPlayer(uuid);

        if (!keyExists(key)) {
            return;
        }

        cvs.computeIfPresent(uuid, (uuidFromMap, cvEntry) -> {
            cvEntry.computeIfPresent(key, (k, val) -> Math.max(0, val - value));
            return cvEntry;
        });

        player.sendMessage("Decreased " + key + " by " + value);
        player.sendMessage("Nowa wartość " + key + ": " + cvs.get(uuid).get(key));
    }

    public static void set(String key, Integer value, UUID uuid) {
        Player player = Bukkit.getPlayer(uuid);

        if (!keyExists(key)) {
            return;
        }

        cvs.computeIfAbsent(uuid, k -> new HashMap<>()).put(key, value);

        player.sendMessage("Set " + key + " to " + value);
        player.sendMessage("Nowa wartość " + key + ": " + cvs.get(uuid).get(key));
    }

    public static boolean keyExists(String key) {
        return keys.contains(key);
    }

    public static int get(UUID uuid, String key) {
        Map<String, Integer> innerMap = cvs.get(uuid);

        if (innerMap == null)
            return 0;

        return innerMap.getOrDefault(key, 0);
    }
}
