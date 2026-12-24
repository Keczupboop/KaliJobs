package net.kali.kaliJobs.Utils;

import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class StringUtils {
    public static List<Component> formatLore(List<String> toFormat, Player player) {
        List<Component> toReturn = new ArrayList<>();

        for (String line : toFormat) {
            line = PlaceholderAPI.setPlaceholders(player, line);

            toReturn.add(MiniMessage.miniMessage().deserialize(line).decoration(TextDecoration.ITALIC, false));
        }

        return toReturn;
    }
}
