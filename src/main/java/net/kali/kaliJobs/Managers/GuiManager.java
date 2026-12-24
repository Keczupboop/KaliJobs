package net.kali.kaliJobs.Managers;

import net.kali.kaliJobs.Data.JobsGuiInfo;
import net.kali.kaliJobs.GUI.JobsGUI;
import net.kali.kaliJobs.KaliJobs;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.*;
import java.util.function.Consumer;

public class GuiManager {
    private final KaliJobs plugin;

    private Inventory jobsGuiTemplate;
    private JobsGuiInfo jobsGuiInfo;

    private HiringManager hiringManager;

    private Map<UUID, JobsGUI> guis = new HashMap<>();

    public GuiManager(KaliJobs plugin) {
        this.plugin = plugin;
        this.hiringManager = plugin.getHiringManager();
    }

    public void reload() {
        jobsGuiInfo = plugin.getConfigManager().getJobsGuiInfo();
        jobsGuiTemplate = makeTemplate();
    }

    public void openGUI(Player player) {
        guis.put(player.getUniqueId(), new JobsGUI(player, jobsGuiInfo, jobsGuiTemplate, hiringManager));
    }

    private Inventory makeTemplate() {
        Map<Integer, ItemStack> items = new HashMap<>();

        //======================//
        //        FILLERS       //
        //======================//
        ItemStack fillerItem = makeItem(Material.GRAY_STAINED_GLASS_PANE, Component.empty(), new ArrayList<>());
        for (int slot : jobsGuiInfo.fillerSlots) {
            items.put(slot, fillerItem);
        }

        //======================//
        //       INFO SIGN      //
        //======================//
        for (int slot : jobsGuiInfo.infoSignSlots) {
            items.put(slot, jobsGuiInfo.infoSign.getItem());
        }

        Inventory inv = Bukkit.createInventory(null, 45, MiniMessage.miniMessage().deserialize("<red>Nie powinnieneś tego widzieć"));
        for (Map.Entry<Integer, ItemStack> entry : items.entrySet()) {
            inv.setItem(entry.getKey(), entry.getValue());
        }
        return inv;
    }

    private ItemStack makeItem(Material material,Component displayName, List<Component> lore) {
        ItemStack item = new ItemStack(material);

        ItemMeta meta = item.getItemMeta();
        meta.lore(lore);
        meta.displayName(displayName);

        item.setItemMeta(meta);

        return item;
    }
}
