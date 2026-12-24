package net.kali.kaliJobs.Data;

import net.kali.kaliJobs.Utils.StringUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class JobItem {
    public Material material;

    public Component displayName;
    public List<String> lore;

    public JobItem(Material material, Component displayName, List<String> lore) {
        this.material = material;
        this.displayName = displayName;
        this.lore = lore;
    }

    public ItemStack getItem(Player player) {
        ItemStack item = new ItemStack(material);

        ItemMeta meta = item.getItemMeta();

        meta.displayName(displayName);
        meta.lore(StringUtils.formatLore(lore, player));

        item.setItemMeta(meta);
        return item;
    }
}
