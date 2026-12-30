package com.example.mummychappal;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.Vector;

public class MummyChappal extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("MummyChappal enabled for Paper 1.21.1!");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!command.getName().equalsIgnoreCase("chappal")) {
            return false;
        }

        if (!sender.hasPermission("mummychappal.use")) {
            sender.sendMessage(ChatColor.RED + "Aapke paas is command ki permission nahi hai.");
            return true;
        }

        if (args.length != 1) {
            sender.sendMessage(ChatColor.YELLOW + "Istemaal: /chappal <player>");
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[0]);
        if (target == null) {
            sender.sendMessage(ChatColor.RED + "Player online nahi mila.");
            return true;
        }

        Vector knockback = target.getLocation().getDirection().multiply(-0.6).setY(0.45);
        target.setVelocity(knockback);
        target.playSound(target.getLocation(), Sound.ENTITY_PLAYER_HURT, 1.0f, 1.2f);
        target.sendMessage(ChatColor.RED + "Mummy ki chappal lag gayi! " + ChatColor.GRAY + "(" + sender.getName() + ")");
        sender.sendMessage(ChatColor.GREEN + target.getName() + " ko chappal pad gayi.");
        return true;
    }
}
