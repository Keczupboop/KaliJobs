package net.kali.kaliJobs.Data;

import net.kali.kaliJobs.Configs.JobConfig;
import net.kyori.adventure.text.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JobsGuiInfo {
    public List<Integer> fillerSlots = new ArrayList<>();
    public List<Integer> airSlots = new ArrayList<>();
    public List<Integer> playerProfileSlots = new ArrayList<>();
    public List<Integer> infoSignSlots = new ArrayList<>();

    //ZMIOENIC NA MAP<STRING, LIST<ST>>
    public Map<Integer, String> jobsSlots = new HashMap<>();
    //ItemString -> Job config
    public Map<String, JobConfig> jobConfigs;

    //Info sign
    public InfoSign infoSign;

    public Component title;

    public JobsGuiInfo(InfoSign infoSign, Component title, Map<String, JobConfig> jobConfigs) {
        this.infoSign = infoSign;
        this.title = title;
        this.jobConfigs = jobConfigs;
    }

    public void format(String[] rows) {
        for (int row = 0; row < rows.length; row++) {
            String cleanLine = rows[row].replaceAll("\\s+", "");

            for (int col = 0; col < cleanLine.length(); col++) {
                char ch = cleanLine.charAt(col);
                int slot = col + row * 9;

                switch (ch) {
                    case '#':
                        fillerSlots.add(slot);
                        break;
                    case 'x':
                        airSlots.add(slot);
                        break;
                    case 'P':
                        playerProfileSlots.add(slot);
                        break;
                    case 'S':
                        infoSignSlots.add(slot);
                        break;
                    default:
                        jobsSlots.put(slot, String.valueOf(ch));
                        break;
                }
            }
        }
    }
}
