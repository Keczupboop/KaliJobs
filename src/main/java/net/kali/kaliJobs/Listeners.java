package net.kali.kaliJobs;

import net.kali.kaliJobs.GUI.JobsGUI;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class Listeners implements Listener {

    @EventHandler
    public void onInvClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) return;

        if (event.getView().getTopInventory().getHolder() instanceof JobsGUI gui) {
            event.setCancelled(true);
            int rawSlot = event.getRawSlot();
            if (rawSlot < 0 || rawSlot >= event.getView().getTopInventory().getSize()) {
                return;
            }

            gui.handleInvClick(player, rawSlot);
        }
    }
}
