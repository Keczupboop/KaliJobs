package net.kali.kaliJobs.FancyNPCs;

import de.oliver.fancynpcs.api.actions.NpcAction;
import de.oliver.fancynpcs.api.actions.executor.ActionExecutionContext;
import net.kali.kaliJobs.Configs.ConfigManager;
import net.kali.kaliJobs.KaliJobs;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;

public class TestAction extends NpcAction {
    private final KaliJobs plugin;
    private ConfigManager configManager;

    public TestAction(KaliJobs plugin) {
        this.plugin = plugin;
        configManager = plugin.getConfigManager();

        super("test_action", false);
    }

    @Override
    public void execute(@NotNull ActionExecutionContext context, @Nullable String value) {
        Player player = context.getPlayer();

        if (player == null)
            return;

        //Ticks -> Message
        List<DialogRecord> dialog = configManager.getDialog("drwal");

        for (DialogRecord record : dialog) {
            if (record.ticks() == 0) {
                player.sendMessage(MiniMessage.miniMessage().deserialize(record.message()));
                continue;
            }

            Bukkit.getScheduler().runTaskLater(plugin, () -> {
                player.sendMessage(MiniMessage.miniMessage().deserialize(record.message()));
            }, record.ticks());
        }
    }
}
