package net.kali.kaliJobs;

import ch.njol.skript.Skript;
import net.kali.kaliJobs.CMD.JobCMD;
import net.kali.kaliJobs.Configs.CVConfigManager;
import net.kali.kaliJobs.Configs.ConfigManager;
import net.kali.kaliJobs.Expansions.PlaceholderAPIExpansion;
import net.kali.kaliJobs.FancyNPCs.FancyNPCsExpansion;
import net.kali.kaliJobs.Managers.CVManager;
import net.kali.kaliJobs.Managers.GuiManager;
import net.kali.kaliJobs.Managers.HiringManager;
import net.kali.kaliJobs.Managers.JobConfigManager;
import net.kali.kaliJobs.Skript.ElementsModule;
import net.kali.kaliJobs.Utils.DialogUtils;
import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;
import org.skriptlang.skript.addon.SkriptAddon;

public final class KaliJobs extends JavaPlugin {
    private ConfigManager configManager;
    private CVConfigManager cvConfigManager;
    private JobConfigManager jobConfigManager;

    private GuiManager guiManager;
    private CVManager cvManager;
    private HiringManager hiringManager;

    //Expansions
    private FancyNPCsExpansion fancyNPCsExpansion;
    private SkriptAddon skriptAddon;

    KaliJobs instance;

    @Override
    public void onEnable() {
        instance = this;

        configManager = new ConfigManager(this);
        cvConfigManager = new CVConfigManager(this);
        jobConfigManager = new JobConfigManager(this);

        hiringManager = new HiringManager(this);
        guiManager = new GuiManager(this);
        cvManager = new CVManager(this);

        registerExpansions();
        reload();

        registerCommands();
        registerEvents();
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public void reload() {
        configManager.reload();
        cvConfigManager.reload();

        //hiringManager.reload();
        guiManager.reload();
        cvManager.reload();

        //Unregistering & registering
        fancyNPCsExpansion.reload();
    }

    public void registerExpansions() {
        if (getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new PlaceholderAPIExpansion(this).register();
            getLogger().info("Podłączono się do API PlaceholderAPI.");
        } else {
            getLogger().info("Nie znaleziono PlaceholderAPI na serwerze. Plugin nie będzie korzystał z PAPI.");
        }

        fancyNPCsExpansion = new FancyNPCsExpansion(this);

        //Skript
        skriptAddon = Skript.instance().registerAddon(KaliJobs.class, getName());
        skriptAddon.loadModules(new ElementsModule());
        getLogger().info("Podłączono się do Skript.");
    }

    public void registerCommands() {
        PluginCommand cmd = getCommand("jobs");

        JobCMD jobCMD = new JobCMD(this);
        cmd.setExecutor(jobCMD);
    }

    public void registerEvents() {
        Bukkit.getPluginManager().registerEvents(new Listeners(), this);
    }

    public KaliJobs getInstance() {
        return instance;
    }
    public SkriptAddon getSkriptAddon() {
        return skriptAddon;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }
    public CVConfigManager getCvConfigManager() {
        return cvConfigManager;
    }
    public JobConfigManager getJobConfigManager() {
        return jobConfigManager;
    }

    public GuiManager getGuiManager() {
        return guiManager;
    }
    public CVManager getCvManager() {
        return cvManager;
    }
    public HiringManager getHiringManager() {
        return hiringManager;
    }

    public FancyNPCsExpansion getFancyNPCsExpansion() {
        return fancyNPCsExpansion;
    }
}
