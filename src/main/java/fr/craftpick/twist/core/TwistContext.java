package fr.craftpick.twist.core;

import fr.craftpick.twist.CraftpickTwistPlugin;

public final class TwistContext {

    private final CraftpickTwistPlugin plugin;

    public TwistContext(CraftpickTwistPlugin plugin) {
        this.plugin = plugin;
    }

    public CraftpickTwistPlugin getPlugin() {
        return plugin;
    }
}
