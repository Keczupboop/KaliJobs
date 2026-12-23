package net.kali.kaliJobs.GUI;

import net.kali.kaliJobs.Configs.JobConfig;
import net.kali.kaliJobs.Data.JobsGuiInfo;
import net.kali.kaliJobs.Data.Requirement.RequirementRecord;
import net.kali.kaliJobs.RequirementsUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class JobsGUI implements InventoryHolder {
    //Pamietac ze jak ktos zamknie inventory to musze usuwac to gowno z mapy
    private Player player;

    private Inventory inventory;

    private Inventory guiTemplate;
    private JobsGuiInfo guiInfo;

    public JobsGUI(Player player, JobsGuiInfo guiInfo, Inventory guiTemplate) {
        this.player = player;
        this.guiInfo = guiInfo;
        this.guiTemplate = guiTemplate;

        inventory = Bukkit.createInventory(this, 45, guiInfo.title);
        inventory.setContents(guiTemplate.getContents());

        player.openInventory(inventory);
        render();
    }

    private void render() {
        for (Map.Entry<Integer, String> entry : guiInfo.jobsSlots.entrySet()) {
            int slot = entry.getKey();
            String ch = entry.getValue();

            JobConfig jobConfig = guiInfo.jobConfigs.get(ch);

            setIfChanged(slot, jobConfig.getItem());
        }

//        int pageSize = rewardSlots.size();
//        int start = currentPage * pageSize;
//
//        for (int i = 0; i < pageSize; i++) {
//            int slot = rewardSlots.get(i);
//            int rewardIndex = start + i;
//
//            if (rewardIndex < rewards.size()) {
//                Reward reward = rewards.get(rewardIndex + 1); //Getting reward by day so index + 1 to get day
//                RewardState state = getRewardState(reward); //Getting state
//
//                setIfChanged(slot, reward.rewardItem.getItem(state, player)); //Setting item in GUI
//                rewardDay.put(slot, reward.day); //Putting slot -> day so that I can collect this day in the inventory click handling fn
//            }
//            else {
//                setIfChanged(slot, null);
//                rewardDay.remove(slot);
//            }
//        }

        //Player profile
        for (int slot : guiInfo.playerProfileSlots) {
            setIfChanged(slot, new ItemStack(Material.BARRIER));
        }
        //setIfChanged(guiInfo.playerProfileSlot, playerProfileData.getItem(player));
    }

    private void setIfChanged(int slot, ItemStack next) {
        ItemStack current = inventory.getItem(slot);
        if (!Objects.equals(current, next)) {
            inventory.setItem(slot, next);
        }
    }

    public void handleInvClick(int rawSlot) {
        String ch = guiInfo.jobsSlots.getOrDefault(rawSlot, "");
        if (!ch.isEmpty()) {
            JobConfig config = guiInfo.jobConfigs.get(ch);
            player.sendMessage("Kliknąłeś " + ch + " " + config.id);

            for (RequirementRecord req : config.getRequirements()) {
                boolean check = RequirementsUtils.parseRequirement(req, player.getUniqueId());
                if (!check) {
                    player.sendMessage("Nie przechodzisz testu");
                    return;
                }
            }
            player.sendMessage("Przeszedłeś!");
        }
    }

    @Override
    public @NotNull Inventory getInventory() {
        return inventory;
    }
}
