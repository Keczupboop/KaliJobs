package net.kali.kaliJobs.CMD;

import net.kali.kaliJobs.Configs.ConfigManager;
import net.kali.kaliJobs.KaliJobs;
import net.kali.kaliJobs.Managers.GuiManager;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

public class JobCMD implements CommandExecutor {
    private final KaliJobs plugin;
    private ConfigManager configManager;
    private GuiManager guiManager;

    public JobCMD(KaliJobs plugin) {
        this.plugin = plugin;
        this.configManager = plugin.getConfigManager();
        this.guiManager = plugin.getGuiManager();
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] args) {
        if (!(sender instanceof Player player)) {
            //DODAĆ TU NONPLAYER COMMANDS ITP
            return true;
        }

        if (args.length == 0) {
            guiManager.openGUI(player);
            return true;
        }

        if (args.length < 2) {
            wrongUsage(sender);
            return true;
        }

        String arg1 = args[0];
        String arg2 = args[0];

        if (arg1.equalsIgnoreCase("admin")) {
            return adm(sender, args);
        }

        return true;
    }

    private void wrongUsage(CommandSender sender) {
        return;
    }

    private boolean adm(CommandSender sender, String[] args) {
        if (!sender.hasPermission("kalijobs.adm")) {
            //messageManager.send(sender, "no-permission", null);
            return true;
        }

        if (args.length < 2) {
            wrongUsage(sender);
            return true;
        }

        //2 args cmd
        String arg2 = args[1];
        if (arg2.equalsIgnoreCase("reload")) {
            plugin.reload();
            //messageManager.send(sender, "plugin-reloaded", null);
            return true;
        }

        //Only player commands
        if (!(sender instanceof Player player)) {
            return false;
        }

        wrongUsage(sender);
        return true;
    }
}
