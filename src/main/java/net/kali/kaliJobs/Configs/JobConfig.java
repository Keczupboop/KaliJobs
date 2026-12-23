package net.kali.kaliJobs.Configs;

import net.kali.kaliJobs.Data.Requirement.*;
import net.kali.kaliJobs.Managers.CVManager;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;

public class JobConfig {
    public String id;
    private FileConfiguration config;

    private List<RequirementRecord> requirementRecords;

    public JobConfig(String id, FileConfiguration config) {
        this.id = id;
        this.config = config;

        //All variables
        this.requirementRecords = getRequirementsFromConfig();
    }

    public ItemStack getItem() {
        ConfigurationSection displaySection = config.getConfigurationSection("display");

        ItemStack item = new ItemStack(Material.valueOf(displaySection.getString("material")));
        return item;
    }

    private List<RequirementRecord> getRequirementsFromConfig() {
        List<String> requirementsString = config.getStringList("requirements");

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

    public List<RequirementRecord> getRequirements() {
        return requirementRecords;
    }
}
