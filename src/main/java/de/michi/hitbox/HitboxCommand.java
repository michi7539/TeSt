package de.michi.hitbox;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Command handler for the /hitbox command
 */
public class HitboxCommand implements CommandExecutor {

    private final HitboxManager hitboxManager;

    public HitboxCommand(HitboxManager hitboxManager) {
        this.hitboxManager = hitboxManager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cNur Spieler können diesen Befehl nutzen!");
            return true;
        }

        Player player = (Player) sender;

        if (!player.hasPermission("hitbox.admin")) {
            player.sendMessage("§cDu hast keine Berechtigung für diesen Befehl!");
            return true;
        }

        hitboxManager.toggleHitboxVisualization(player);
        return true;
    }
}
