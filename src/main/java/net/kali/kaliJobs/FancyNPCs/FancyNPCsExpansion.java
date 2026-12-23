package net.kali.kaliJobs.FancyNPCs;

import de.oliver.fancynpcs.api.FancyNpcsPlugin;
import de.oliver.fancynpcs.api.Npc;
import de.oliver.fancynpcs.api.NpcData;
import de.oliver.fancynpcs.api.actions.ActionTrigger;
import net.kali.kaliJobs.Configs.ConfigManager;
import net.kali.kaliJobs.KaliJobs;

public class FancyNPCsExpansion {
    private final KaliJobs plugin;
    private ConfigManager configManager;

    public FancyNPCsExpansion(KaliJobs plugin) {
        this.plugin = plugin;
    }

    public void reload() {
        configManager = plugin.getConfigManager();
    }

    public void register() {
        FancyNpcsPlugin.get().getActionManager().registerAction(new TestAction(plugin));
    }

//    public void hookNPC(String name) {
//        Npc npc = FancyNpcsPlugin.get().getNpcManager().getNpc(name);
//
//        NpcData data = npc.getData();
//        data.addAction(ActionTrigger.ANY_CLICK, 1, FancyNpcsPlugin.get().getActionManager().getActionByName("test_action"), null);
//    }
}
