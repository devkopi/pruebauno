package org.prueba.pruebauno;

// Importamos las clases
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.ChatColor;

// Clase que maneja el comando
public class ComandoHola implements CommandExecutor {

    // Necesitamos una referencia al plugin principal
    private final JavaPlugin plugin;

    // Constructor: recibe una instancia del plugin principal
    public ComandoHola(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    // Este metodo se ejecuta cuando usan el comando
    @Override
    /*
    onCommand(CommandSender sender, Command command, String label, String[] args)

     CommandSender sender -> Quien ejecutó el comando.
     Command command -> Es el objeto que representa el comando
     String label -> Es el texto que el jugador escribió | Ejecutó /pepe1, llega "pepe1"
     String[] args -> Son los argumentos que acompañan al comando | /saludo Juan -> args[0] = Juan
     */

    /* tipos de sender
             Puede ser un jugador (Player)
             Puede ser la consola (Console)
             Puede ser un blockCommand (blockCommand)
     */
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        /*
        Si el objeto sender es de la clase Player

        O sea: si quien ejecutó el comando es un jugador dentro del juego (y no la consola).
        */
        if (sender instanceof Player) {
            // instaceof -> se usa para preguntar de què tipo es un objeto en tiempo de ejecuciòn
            Player jugador = (Player) sender;
            /* Casting
            Como arriba se comprueba que quien està ejecutando el comando pertenece a la clase Jugador

            Basicamente es:
            “Tomá este objeto sender y tratálo como un Player, así puedo usar sus métodos.”
             */



            jugador.sendMessage(ChatColor.GREEN + "¡Hola tú eres: " + ChatColor.RED + jugador.getName() + ChatColor.GREEN +"¡Esto es una prueba!");
            jugador.sendTitle("§b¡Bien hecho!", "§eEl plugin responde correctamente");
        } else {
            sender.sendMessage("Solo un jugador puede usar este comando.");
        }

        return true;
    }
}