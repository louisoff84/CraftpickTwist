package fr.craftpick.twist.core;

import fr.craftpick.twist.CraftpickTwistPlugin;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public final class TwistManager implements Listener {

    private final CraftpickTwistPlugin plugin;
    private final TwistContext ctx;
    private final TwistRegistry registry;
    private final Random random = new Random();

    private boolean bedwarsRunning = false;
    private TwistType activeType;

    public TwistManager(CraftpickTwistPlugin plugin) {
        this.plugin = plugin;
        this.ctx = new TwistContext(plugin);
        this.registry = new TwistRegistry();
    }

    public boolean isBedwarsRunning() {
        return bedwarsRunning;
    }

    public void setBedwarsRunning(boolean bedwarsRunning) {
        boolean changed = this.bedwarsRunning != bedwarsRunning;
        this.bedwarsRunning = bedwarsRunning;
        if (changed && !bedwarsRunning) {
            stop();
        }
        if (changed && bedwarsRunning) {
            if (plugin.getConfig().getBoolean("enabled", true)) {
                rerollAndStart();
            }
        }
    }

    public TwistType getActiveType() {
        return activeType;
    }

    public void start(TwistType type) {
        if (!plugin.getConfig().getBoolean("enabled", true)) {
            return;
        }
        if (!isAllowedByMode()) {
            return;
        }

        stop();

        Twist twist = registry.get(type);
        if (twist == null) {
            return;
        }

        activeType = type;
        twist.onStart(ctx);

        if (plugin.getConfig().getBoolean("twist.announce", true)) {
            Bukkit.broadcastMessage(ChatColor.AQUA + "[Twist] " + ChatColor.WHITE + "Twist actif: " + ChatColor.YELLOW + type.name());
        }
    }

    public void stop() {
        if (activeType == null) {
            return;
        }

        Twist twist = registry.get(activeType);
        TwistType old = activeType;
        activeType = null;

        if (twist != null) {
            twist.onStop(ctx);
        }

        if (plugin.getConfig().getBoolean("twist.announce", true)) {
            Bukkit.broadcastMessage(ChatColor.AQUA + "[Twist] " + ChatColor.WHITE + "Twist stop: " + ChatColor.YELLOW + old.name());
        }
    }

    public void rerollAndStart() {
        TwistType next = pickFromConfigPool();
        if (next != null) {
            start(next);
        }
    }

    private TwistType pickFromConfigPool() {
        List<String> poolRaw = plugin.getConfig().getStringList("twist.random-pool");
        if (poolRaw == null || poolRaw.isEmpty()) {
            return null;
        }

        List<TwistType> pool = new ArrayList<>();
        for (String s : poolRaw) {
            if (s == null) continue;
            try {
                pool.add(TwistType.valueOf(s.trim().toUpperCase()));
            } catch (IllegalArgumentException ignored) {
            }
        }
        if (pool.isEmpty()) {
            return null;
        }

        Collections.shuffle(pool, random);
        return pool.get(0);
    }

    private boolean isAllowedByMode() {
        FileConfiguration cfg = plugin.getConfig();
        ApplyMode mode;
        try {
            mode = ApplyMode.valueOf(cfg.getString("apply.mode", "BEDWARS_ONLY").toUpperCase());
        } catch (IllegalArgumentException e) {
            mode = ApplyMode.BEDWARS_ONLY;
        }

        if (mode == ApplyMode.ALWAYS) {
            return isWorldAllowed();
        }

        return bedwarsRunning && isWorldAllowed();
    }

    private boolean isWorldAllowed() {
        List<String> whitelist = plugin.getConfig().getStringList("apply.world-whitelist");
        List<String> blacklist = plugin.getConfig().getStringList("apply.world-blacklist");

        if (blacklist != null && !blacklist.isEmpty()) {
            for (World w : Bukkit.getWorlds()) {
                if (blacklist.contains(w.getName())) {
                    for (Player p : Bukkit.getOnlinePlayers()) {
                        if (p.getWorld().equals(w)) {
                            return false;
                        }
                    }
                }
            }
        }

        if (whitelist != null && !whitelist.isEmpty()) {
            for (Player p : Bukkit.getOnlinePlayers()) {
                if (!whitelist.contains(p.getWorld().getName())) {
                    return false;
                }
            }
        }

        return true;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        if (activeType == null) return;
        Twist t = registry.get(activeType);
        if (t != null) {
            t.applyToPlayer(ctx, event.getPlayer());
        }
    }

    @EventHandler
    public void onWorldChange(PlayerChangedWorldEvent event) {
        if (activeType == null) return;
        Twist t = registry.get(activeType);
        if (t != null) {
            t.applyToPlayer(ctx, event.getPlayer());
        }
    }

    @EventHandler
    public void onFallDamage(EntityDamageEvent event) {
        if (activeType != TwistType.LOW_GRAVITY) return;
        if (event.getCause() != EntityDamageEvent.DamageCause.FALL) return;
        event.setDamage(event.getDamage() * 0.35);
    }
}
