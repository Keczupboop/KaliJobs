package net.kali.kaliJobs.Managers;

import net.kali.kaliJobs.Configs.JobConfig;
import net.kali.kaliJobs.Data.HiringStage;
import net.kali.kaliJobs.Data.Requirement.RequirementRecord;
import net.kali.kaliJobs.FancyNPCs.DialogRecord;
import net.kali.kaliJobs.KaliJobs;
import net.kali.kaliJobs.Utils.DialogUtils;
import net.kali.kaliJobs.Utils.RequirementsUtils;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.entity.Player;

import java.util.*;

public class HiringManager {
    private KaliJobs plugin;

    private Map<UUID, HiringStage> gettingHired = new HashMap<>();

    public HiringManager(KaliJobs plugin) {
        this.plugin = plugin;
    }

    public void startHiring(Player player, List<DialogRecord> firstDialog) {
        UUID uuid = player.getUniqueId();

        if (gettingHired.containsKey(uuid) && !gettingHired.get(uuid).equals(HiringStage.FIRST_DIALOG))
            return;

        gettingHired.put(uuid, HiringStage.FIRST_DIALOG);
        DialogUtils.parseDialog(firstDialog, player, plugin);

        gettingHired.put(uuid, HiringStage.SELECTING_JOB);
    }

    public void selectedJob(Player player, JobConfig jobConfig) {
        UUID uuid = player.getUniqueId();
        if (!gettingHired.containsKey(uuid))
            return;

        gettingHired.remove(uuid);

        boolean passed = true;
        for (RequirementRecord req : jobConfig.getRequirements()) {
            boolean check = RequirementsUtils.parseRequirement(req, player.getUniqueId());
            if (!check) {
                passed = false;
                break;
            }
        }

        if (!passed) {
            DialogUtils.parseDialog(jobConfig.getFailedDialog(), player, plugin);
            return;
        }

        DialogUtils.parseDialog(jobConfig.getPassedDialog(), player, plugin);
        //Assigning job to player
    }

    public void endHiring(UUID uuid) {
        gettingHired.remove(uuid);
    }

    public HiringStage getHiringStage(UUID uuid) {
        return gettingHired.getOrDefault(uuid, null);
    }
}
