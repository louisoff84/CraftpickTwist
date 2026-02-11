package fr.craftpick.twist.core.twists;

import fr.craftpick.twist.core.Twist;
import fr.craftpick.twist.core.TwistContext;
import fr.craftpick.twist.core.TwistType;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public final class LowGravityTwist implements Twist {

    private static final PotionEffect EFFECT = new PotionEffect(PotionEffectType.SLOW, Integer.MAX_VALUE, 2, false, false);

    @Override
    public TwistType getType() {
        return TwistType.LOW_GRAVITY;
    }

    @Override
    public void onStart(TwistContext ctx) {
        for (Player p : Bukkit.getOnlinePlayers()) {
            applyToPlayer(ctx, p);
        }
    }

    @Override
    public void onStop(TwistContext ctx) {
        for (Player p : Bukkit.getOnlinePlayers()) {
            removeFromPlayer(ctx, p);
        }
    }

    @Override
    public void applyToPlayer(TwistContext ctx, Player player) {
        player.addPotionEffect(EFFECT, true);
    }

    @Override
    public void removeFromPlayer(TwistContext ctx, Player player) {
        player.removePotionEffect(PotionEffectType.SLOW);
    }
}
