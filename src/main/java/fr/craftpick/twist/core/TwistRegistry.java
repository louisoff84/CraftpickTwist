package fr.craftpick.twist.core;

import fr.craftpick.twist.core.twists.DoubleDamageTwist;
import fr.craftpick.twist.core.twists.JumpTwist;
import fr.craftpick.twist.core.twists.LowGravityTwist;
import fr.craftpick.twist.core.twists.NoRegenTwist;
import fr.craftpick.twist.core.twists.SpeedTwist;

import java.util.EnumMap;
import java.util.Map;

public final class TwistRegistry {

    private final Map<TwistType, Twist> twists = new EnumMap<>(TwistType.class);

    public TwistRegistry() {
        register(new SpeedTwist());
        register(new JumpTwist());
        register(new NoRegenTwist());
        register(new DoubleDamageTwist());
        register(new LowGravityTwist());
    }

    private void register(Twist twist) {
        twists.put(twist.getType(), twist);
    }

    public Twist get(TwistType type) {
        return twists.get(type);
    }
}
