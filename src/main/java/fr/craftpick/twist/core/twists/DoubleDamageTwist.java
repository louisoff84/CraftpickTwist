package fr.craftpick.twist.core.twists;

import fr.craftpick.twist.core.Twist;
import fr.craftpick.twist.core.TwistContext;
import fr.craftpick.twist.core.TwistType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public final class DoubleDamageTwist implements Twist, Listener {

    @Override
    public TwistType getType() {
        return TwistType.DOUBLE_DAMAGE;
    }

    @Override
    public void onStart(TwistContext ctx) {
        ctx.getPlugin().getServer().getPluginManager().registerEvents(this, ctx.getPlugin());
    }

    @Override
    public void onStop(TwistContext ctx) {
        EntityDamageByEntityEvent.getHandlerList().unregister(this);
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent event) {
        event.setDamage(event.getDamage() * 2.0);
    }
}
