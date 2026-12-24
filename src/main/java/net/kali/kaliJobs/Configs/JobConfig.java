package net.kali.kaliJobs.Configs;

import net.kali.kaliJobs.Data.JobItem;
import net.kali.kaliJobs.Data.Requirement.*;
import net.kali.kaliJobs.FancyNPCs.DialogRecord;
import net.kali.kaliJobs.Utils.DialogUtils;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class JobConfig {
    public String id;
    private FileConfiguration config;

    //MAIN GUI
    private JobItem jobItem;

    //GETTING HIRED
    private List<RequirementRecord> requirementRecords;
    private List<DialogRecord> passedDialog;
    private List<DialogRecord> failedDialog;

    public JobConfig(String id, FileConfiguration config) {
        this.id = id;
        this.config = config;

        //All variables
        //Main gui
        this.jobItem = getItemFromConfig();

        //Getting hired
        this.requirementRecords = getRequirementsFromConfig();
        this.passedDialog = DialogUtils.getDialogFromConfig(config, "getting-hired.passed", id);
        this.failedDialog = DialogUtils.getDialogFromConfig(config, "getting-hired.failed", id);
    }

    //=============================================
    //              MAIN-GUI
    //=============================================
    private JobItem getItemFromConfig() {
        ConfigurationSection displaySection = config.getConfigurationSection("main-gui.display");

        return new JobItem(Material.valueOf(displaySection.getString("material")),
                MiniMessage.miniMessage().deserialize(displaySection.getString("display-name")).decoration(TextDecoration.ITALIC, false),
                displaySection.getStringList("lore"));
    }

    //=============================================
    //              GETTING-HIRED
    //=============================================
    private List<RequirementRecord> getRequirementsFromConfig() {
        List<String> requirementsString = config.getStringList("getting-hired.requirements");

        List<RequirementRecord> requirements = new ArrayList<>();
        for (String reqString : requirementsString) {
            String[] reqSplit = reqString.split(" ");

            if (reqSplit.length < 3) {
                Bukkit.getLogger().severe("Requirement w configu " + id + " został źle napisany! Powinnien wyglądać tak: 'left operator right', a wygląda tak: " + reqString + "!");
                continue;
            }

            String leftStr = reqSplit[0];
            String opStr = reqSplit[1];
            String rightStr = reqSplit[2];

            ConfigValue left;
            ConfigValue right;

            try {
                left = new IntValue(Integer.parseInt(leftStr));
            } catch (Exception e) {
                left = new StringValue(leftStr);
            }

            try {
                right = new IntValue(Integer.parseInt(rightStr));
            } catch (Exception e) {
                right = new StringValue(rightStr);
            }

            ComparisonOperator operator = ComparisonOperator.fromString(opStr);
            if (operator == null) {
                Bukkit.getLogger().severe("Błędny operator w configu " + id + "!");
                continue;
            }

            requirements.add(new RequirementRecord(left, operator, right));
        }

        return requirements;
    }

    //Getters
    public JobItem getJobItem() {
        return jobItem;
    }
    public List<RequirementRecord> getRequirements() {
        return requirementRecords;
    }

    public List<DialogRecord> getPassedDialog() {
        return passedDialog;
    }
    public List<DialogRecord> getFailedDialog() {
        return failedDialog;
    }
}
