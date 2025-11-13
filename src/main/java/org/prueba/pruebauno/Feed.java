package org.prueba.pruebauno;

// Importamos las clases
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.ChatColor;

public class Feed implements CommandExecutor {

    private final JavaPlugin plugin;
    private static final int comidaMax = 20;

    public Feed(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        // Rechazar cualquier ejecución que no venga de un jugador
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Este comando solo lo puede ejecutar un jugador.");
            return true;
        }

        // Tomá este objeto sender y tratálo como un Player, así puedo usar sus métodos
        Player ejecutor = (Player) sender;

        // /feed (jugador) -> alimentar a otro jugador (requiere permiso)
        if (args.length >= 1) {
            if (!ejecutor.hasPermission("pruebauno.feed.others")) {
                ejecutor.sendMessage(ChatColor.RED + "No tienes permisos suficientes.");
                return true;
            }

            String objetivoNombre = args[0];
            Player objetivo = Bukkit.getPlayerExact(objetivoNombre);

            if (objetivo == null) {
                ejecutor.sendMessage(ChatColor.RED + "Debes de colocar el nombre de algún jugador CONECTADO.");
                return true;
            }

            // Se valida si la persona tiene la comida llena.
            if (objetivo.getFoodLevel() >= comidaMax) {
                if (objetivo.equals(ejecutor)) {
                    ejecutor.sendMessage(ChatColor.RED + "Ya tienes la barra de comida llena.");
                } else {
                    ejecutor.sendMessage(ChatColor.RED + objetivo.getName() + " ya tiene la barra de comida llena.");
                }
                return true;
            }

            objetivo.setFoodLevel(comidaMax);
            objetivo.setSaturation(20);

            if (objetivo.equals(ejecutor)) {
                ejecutor.sendMessage(ChatColor.GREEN + "Te has alimentado completamente.");
            } else {
                ejecutor.sendMessage(ChatColor.GREEN + "Has alimentado a " + ChatColor.YELLOW + objetivo.getName() + ChatColor.GREEN + " completamente.");
                objetivo.sendMessage(ChatColor.GREEN + "Has sido alimentado por " + ChatColor.YELLOW + ejecutor.getName() + ChatColor.GREEN + ".");
            }

            return true;
        }

        // /feed -> sin argumentos
        int comidaActual = ejecutor.getFoodLevel();
        if (comidaActual >= comidaMax) {
            ejecutor.sendMessage(ChatColor.RED + "Ya tienes la barra de comida llena.");
            return true;
        } else {
            ejecutor.setFoodLevel(comidaMax);
            ejecutor.setSaturation(20);

            ejecutor.sendMessage(ChatColor.GREEN + "¡Se completó tu comida!");
            return true;
        }
    }
}