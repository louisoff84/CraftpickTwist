package fr.craftpick.twist.core;

import org.bukkit.entity.Player;

public interface Twist {

    TwistType getType();

    void onStart(TwistContext ctx);

    void onStop(TwistContext ctx);

    default void applyToPlayer(TwistContext ctx, Player player) {
    }

    default void removeFromPlayer(TwistContext ctx, Player player) {
    }
}
