package fr.craftpick.twist;

import fr.craftpick.twist.bedwars.BedWarsHook;
import fr.craftpick.twist.commands.TwistCommand;
import fr.craftpick.twist.core.TwistManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class CraftpickTwistPlugin extends JavaPlugin {

    private TwistManager twistManager;
    private BedWarsHook bedWarsHook;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        this.twistManager = new TwistManager(this);
        this.bedWarsHook = new BedWarsHook(this, twistManager);

        if (getCommand("twist") != null) {
            getCommand("twist").setExecutor(new TwistCommand(this, twistManager));
        }

        Bukkit.getPluginManager().registerEvents(twistManager, this);

        bedWarsHook.register();

        getLogger().info("Enabled.");
    }

    @Override
    public void onDisable() {
        if (twistManager != null) {
            twistManager.stop();
        }
        getLogger().info("Disabled.");
    }
}
