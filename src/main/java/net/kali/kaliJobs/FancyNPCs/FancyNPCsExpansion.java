package net.kali.kaliJobs.FancyNPCs;

import de.oliver.fancynpcs.api.FancyNpcsPlugin;
import de.oliver.fancynpcs.api.Npc;
import de.oliver.fancynpcs.api.NpcData;
import de.oliver.fancynpcs.api.actions.ActionTrigger;
import de.oliver.fancynpcs.api.actions.NpcAction;
import net.kali.kaliJobs.Configs.ConfigManager;
import net.kali.kaliJobs.Data.NpcInfo;
import net.kali.kaliJobs.KaliJobs;

public class FancyNPCsExpansion {
    private final KaliJobs plugin;
    private ConfigManager configManager;

    private NpcInfo npcInfo;

    private TestAction action;

    public FancyNPCsExpansion(KaliJobs plugin) {
        this.plugin = plugin;
        configManager = plugin.getConfigManager();
    }

    public void reload() {
        String lastActionName;
        if (npcInfo == null || npcInfo.actionName == null) {
            lastActionName = null;
        }
        else {
            lastActionName = npcInfo.actionName;
        }
        npcInfo = configManager.getNpcInfo();


        if (lastActionName != null) {
            if (!lastActionName.equals(npcInfo.actionName)) {
                unregister();
            }
        }

        if (lastActionName == null || !lastActionName.equals(npcInfo.actionName)) {
            register();
        }
        else {
            reloadAction();
        }
    }

    public void register() {
        action = new TestAction(plugin, npcInfo);
        FancyNpcsPlugin.get().getActionManager().registerAction(action);
    }

    public void unregister() {
        if (action != null) {
            FancyNpcsPlugin.get().getActionManager().unregisterAction(action);
        }
    }

    public void reloadAction() {
        action.reload(npcInfo);
    }

//    public void hookNPC(String name) {
//        Npc npc = FancyNpcsPlugin.get().getNpcManager().getNpc(name);
//
//        NpcData data = npc.getData();
//        data.addAction(ActionTrigger.ANY_CLICK, 1, FancyNpcsPlugin.get().getActionManager().getActionByName("test_action"), null);
//    }
}
