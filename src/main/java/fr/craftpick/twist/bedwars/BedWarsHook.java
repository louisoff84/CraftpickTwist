package fr.craftpick.twist.bedwars;

import fr.craftpick.twist.CraftpickTwistPlugin;
import fr.craftpick.twist.core.TwistManager;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

import java.lang.reflect.Method;

public final class BedWarsHook {

    private final CraftpickTwistPlugin plugin;
    private final TwistManager twistManager;

    public BedWarsHook(CraftpickTwistPlugin plugin, TwistManager twistManager) {
        this.plugin = plugin;
        this.twistManager = twistManager;
    }

    public void register() {
        if (Bukkit.getPluginManager().getPlugin("BedWars1058") == null) {
            plugin.getLogger().warning("BedWars1058 not found. You can still use /twist start|stop to test.");
            return;
        }

        try {
            Class.forName("com.andrei1058.bedwars.api.events.gameplay.GameStateChangeEvent");
            Bukkit.getPluginManager().registerEvents(new GameStateListener(twistManager), plugin);
            plugin.getLogger().info("Hooked into BedWars1058 via GameStateChangeEvent.");
        } catch (ClassNotFoundException e) {
            plugin.getLogger().warning("BedWars1058 API event GameStateChangeEvent not found. Hook disabled.");
        }
    }

    public static final class GameStateListener implements Listener {

        private final TwistManager twistManager;
        private final Method getNewState;

        public GameStateListener(TwistManager twistManager) {
            this.twistManager = twistManager;

            Method m = null;
            try {
                Class<?> cls = Class.forName("com.andrei1058.bedwars.api.events.gameplay.GameStateChangeEvent");
                m = cls.getMethod("getNewState");
            } catch (Exception ignored) {
            }
            this.getNewState = m;
        }

        @EventHandler(priority = EventPriority.MONITOR)
        public void onAnyEvent(Event event) {
            if (!event.getClass().getName().equals("com.andrei1058.bedwars.api.events.gameplay.GameStateChangeEvent")) {
                return;
            }
            if (getNewState == null) {
                return;
            }

            Object newStateObj;
            try {
                newStateObj = getNewState.invoke(event);
            } catch (Exception ignored) {
                return;
            }

            String s = String.valueOf(newStateObj);
            if (s == null) return;
            String state = s.toLowerCase();

            boolean running = state.contains("playing") || state.contains("game") || state.contains("in_game") || state.contains("running");
            boolean ended = state.contains("restarting") || state.contains("ending") || state.contains("stopping") || state.contains("lobby") || state.contains("waiting");

            if (running) {
                twistManager.setBedwarsRunning(true);
            } else if (ended) {
                twistManager.setBedwarsRunning(false);
            }
        }
    }
}
