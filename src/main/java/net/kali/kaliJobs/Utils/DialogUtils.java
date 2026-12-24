package net.kali.kaliJobs.Utils;

import net.kali.kaliJobs.FancyNPCs.DialogAction;
import net.kali.kaliJobs.FancyNPCs.DialogRecord;
import net.kali.kaliJobs.KaliJobs;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DialogUtils {
    /**
     * Getting dialog from config
     *
     * @param config Config from which the dialog will be read
     * @param path Path to the dialog in the config
     * @param fileName Name of the config file. Used to print errors etc.
     *
     * @return List of DialogRecord, that contains all dialog delays and actions
     * */
    public static List<DialogRecord> getDialogFromConfig(ConfigurationSection config, String path, String fileName) {
        List<DialogRecord> dialog = new ArrayList<>();

        for (Map<?, ?> entry : config.getMapList(path)) {
            int ticks = (int) entry.get("ticks");
            String rawAction = String.valueOf(entry.get("action"));

            DialogAction action = DialogUtils.parseAction(rawAction);
            if (action == null) {
                Bukkit.getLogger().severe("Akcja " + rawAction + " nie istnieje! Config: " + fileName + " Ścieżka do dialogu: " + path);
                continue;
            }

            dialog.add(new DialogRecord(ticks, action));
        }

        return dialog;
    }

    public static void parseDialog(List<DialogRecord> dialog, Player player, KaliJobs plugin) {
        for (DialogRecord record : dialog) {
            switch (record.dialogAction()) {
                case DialogAction.Message(String message) -> {
                    if (record.ticks() == 0) {
                        player.sendMessage(MiniMessage.miniMessage().deserialize(message));
                    }
                    else {
                        Bukkit.getScheduler().runTaskLater(plugin, () -> {
                            player.sendMessage(MiniMessage.miniMessage().deserialize(message));
                        }, record.ticks());
                    }
                }
                case DialogAction.OpenGui() -> {
                    Bukkit.getScheduler().runTaskLater(plugin, () -> {
                        plugin.getGuiManager().openGUI(player);
                    }, record.ticks());
                    //OPENING GUI
                }
            }
        }
    }

    public static DialogAction parseAction(String rawAction) {
        if (rawAction.startsWith("message(") && rawAction.endsWith(")")) {
            String message = rawAction.substring(8, rawAction.length() - 1);

            return new DialogAction.Message(message);
        }
        else if (rawAction.equalsIgnoreCase("openGUI()")) {
            return new DialogAction.OpenGui();
        }

        return null;
    }
}
