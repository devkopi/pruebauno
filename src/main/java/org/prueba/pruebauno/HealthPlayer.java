package org.prueba.pruebauno;

// Importamos las clases
import org.bukkit.attribute.Attribute;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.ChatColor;

public class HealthPlayer implements CommandExecutor {

    private final JavaPlugin plugin;

    public HealthPlayer(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        // Verificamos que el comando lo ejecute un jugador más no una consola
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Este comando solo lo pueden usar los jugadores");
            return true;
        }

        Player jugador = (Player) sender;

        // Obtenemos salud actual y salud maxima
        double saludActual = jugador.getHealth();
        double saludMax = jugador.getMaxHealth();

        // Comprobamos si la salud está completa

        if (saludActual >= saludMax) {
            jugador.sendMessage(ChatColor.GREEN + "[PLUGIN]" + ChatColor.RED + "El jugado tiene salud Maxima");
        } else {
            jugador.setHealth(saludMax);
            jugador.sendMessage(ChatColor.GREEN + "¡Se completó la salud del jugador!");
        }
        return true;
    }
}