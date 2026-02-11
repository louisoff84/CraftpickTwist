package fr.craftpick.twist.commands;

import fr.craftpick.twist.CraftpickTwistPlugin;
import fr.craftpick.twist.core.TwistManager;
import fr.craftpick.twist.core.TwistType;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public final class TwistCommand implements CommandExecutor {

    private final TwistManager twistManager;

    public TwistCommand(CraftpickTwistPlugin plugin, TwistManager twistManager) {
        this.twistManager = twistManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("twist.admin")) {
            sender.sendMessage(ChatColor.RED + "No permission.");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage(ChatColor.YELLOW + "/twist start <TYPE>");
            sender.sendMessage(ChatColor.YELLOW + "/twist stop");
            sender.sendMessage(ChatColor.YELLOW + "/twist status");
            sender.sendMessage(ChatColor.YELLOW + "/twist reroll");
            sender.sendMessage(ChatColor.YELLOW + "/twist list");
            return true;
        }

        String sub = args[0].toLowerCase();
        switch (sub) {
            case "start":
                if (args.length < 2) {
                    sender.sendMessage(ChatColor.RED + "Usage: /twist start <TYPE>");
                    return true;
                }
                try {
                    TwistType type = TwistType.valueOf(args[1].toUpperCase());
                    twistManager.start(type);
                    sender.sendMessage(ChatColor.GREEN + "Started: " + type.name());
                } catch (IllegalArgumentException e) {
                    sender.sendMessage(ChatColor.RED + "Unknown type. Use /twist list");
                }
                return true;
            case "stop":
                twistManager.stop();
                sender.sendMessage(ChatColor.GREEN + "Stopped.");
                return true;
            case "status":
                sender.sendMessage(ChatColor.AQUA + "BedWars running: " + ChatColor.WHITE + twistManager.isBedwarsRunning());
                sender.sendMessage(ChatColor.AQUA + "Active twist: " + ChatColor.WHITE + (twistManager.getActiveType() == null ? "none" : twistManager.getActiveType().name()));
                return true;
            case "reroll":
                twistManager.rerollAndStart();
                sender.sendMessage(ChatColor.GREEN + "Rerolled.");
                return true;
            case "list":
                StringBuilder sb = new StringBuilder();
                for (TwistType t : TwistType.values()) {
                    if (sb.length() > 0) sb.append(", ");
                    sb.append(t.name());
                }
                sender.sendMessage(ChatColor.YELLOW + "Twists: " + sb);
                return true;
            default:
                sender.sendMessage(ChatColor.RED + "Unknown subcommand.");
                return true;
        }
    }
}
