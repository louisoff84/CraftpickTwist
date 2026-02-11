package fr.craftpick.twist.core.twists;

import fr.craftpick.twist.core.Twist;
import fr.craftpick.twist.core.TwistContext;
import fr.craftpick.twist.core.TwistType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityRegainHealthEvent;

public final class NoRegenTwist implements Twist, Listener {

    @Override
    public TwistType getType() {
        return TwistType.NO_REGEN;
    }

    @Override
    public void onStart(TwistContext ctx) {
        ctx.getPlugin().getServer().getPluginManager().registerEvents(this, ctx.getPlugin());
    }

    @Override
    public void onStop(TwistContext ctx) {
        EntityRegainHealthEvent.getHandlerList().unregister(this);
    }

    @EventHandler
    public void onRegen(EntityRegainHealthEvent event) {
        switch (event.getRegainReason()) {
            case REGEN:
            case SATIATED:
            case MAGIC_REGEN:
                event.setCancelled(true);
                break;
            default:
                break;
        }
    }
}
