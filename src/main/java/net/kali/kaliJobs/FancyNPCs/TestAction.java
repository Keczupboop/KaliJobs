package net.kali.kaliJobs.FancyNPCs;

import de.oliver.fancynpcs.api.actions.NpcAction;
import de.oliver.fancynpcs.api.actions.executor.ActionExecutionContext;
import net.kali.kaliJobs.Configs.ConfigManager;
import net.kali.kaliJobs.Data.NpcInfo;
import net.kali.kaliJobs.KaliJobs;
import net.kali.kaliJobs.Managers.GuiManager;
import net.kali.kaliJobs.Managers.HiringManager;
import net.kali.kaliJobs.Utils.DialogUtils;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public class TestAction extends NpcAction {
    private final KaliJobs plugin;
    private HiringManager hiringManager;
    private NpcInfo npcInfo;

    public TestAction(KaliJobs plugin, NpcInfo npcInfo) {
        this.plugin = plugin;
        hiringManager = plugin.getHiringManager();
        this.npcInfo = npcInfo;

        super(npcInfo.actionName, false);
    }

    public void reload(NpcInfo npcInfo) {
        this.npcInfo = npcInfo;
    }

    @Override
    public void execute(@NotNull ActionExecutionContext context, @Nullable String value) {
        Player player = context.getPlayer();

        if (player == null)
            return;

        hiringManager.startHiring(player, npcInfo.dialog);
//        for (DialogRecord record : npcInfo.dialog) {
//            switch (record.dialogAction()) {
//                case DialogAction.Message(String message) -> {
//                    if (record.ticks() == 0) {
//                        player.sendMessage(MiniMessage.miniMessage().deserialize(message));
//                    }
//                    else {
//                        Bukkit.getScheduler().runTaskLater(plugin, () -> {
//                            player.sendMessage(MiniMessage.miniMessage().deserialize(message));
//                        }, record.ticks());
//                    }
//                }
//                case DialogAction.OpenGui() -> {
//                    Bukkit.getScheduler().runTaskLater(plugin, () -> {
//                        guiManager.openGUI(player);
//                    }, record.ticks());
//                    //OPENING GUI
//                }
//            }
//        }
    }
}
