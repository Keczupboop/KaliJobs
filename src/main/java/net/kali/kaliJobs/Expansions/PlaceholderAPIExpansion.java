package net.kali.kaliJobs.Expansions;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import net.kali.kaliJobs.KaliJobs;
import net.kali.kaliJobs.Managers.CVManager;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class PlaceholderAPIExpansion extends PlaceholderExpansion {
    private final KaliJobs plugin;

    public PlaceholderAPIExpansion(KaliJobs plugin) {
        this.plugin = plugin;
    }

    @Override
    public @NotNull String getIdentifier() {
        return "kalijobs";
    }

    @Override
    public @NotNull String getAuthor() {
        return "Kali_Jesc";
    }

    @Override
    public @NotNull String getVersion() {
        return "1.0";
    }

    @Override
    public String onPlaceholderRequest(Player player, @NotNull String params) {
        if (player == null) return "";

        String toReturn = null;
        if (params.startsWith("cv_value_")) {
            String key = params.replace("cv_value_", "");
            toReturn = String.valueOf(CVManager.get(player.getUniqueId(), key));
        }

        return toReturn;
    }
}
