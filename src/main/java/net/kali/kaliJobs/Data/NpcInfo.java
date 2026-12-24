package net.kali.kaliJobs.Data;

import net.kali.kaliJobs.FancyNPCs.DialogRecord;

import java.util.List;

public class NpcInfo {
    public String actionName;
    public List<DialogRecord> dialog;

    public NpcInfo(String actionName, List<DialogRecord> dialog) {
        this.actionName = actionName;
        this.dialog = dialog;
    }
}
