package org.prueba.pruebauno;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.ChatColor;

// JavaPlugin es la clase base que todos los pluign deben de tener
// Significa que la clase hereda el comportamiento de los plugins gracias a JavaPlugin


public final class Pruebauno extends JavaPlugin {

    /* Hey Spigot, esta clase es mi plugin.
    Cargala con onEnable cuando inicie el servidor
    */
    @Override
    public void onEnable() {
        // Cuando el plugin se carga y/o se inicia el servidor
        getLogger().info(ChatColor.GREEN + "[PLUGINTEST] Se activo correctamente");

        // Registramos los comandos

        // 1er parametro: "saludo" | Como está en el .yml
        // 2do parametro: Nombre del archivo del comando

        this.getCommand("saludo").setExecutor(new ComandoHola(this));
        this.getCommand("health").setExecutor(new HealthPlayer(this));
        this.getCommand("feed").setExecutor(new Feed(this));
    }

    @Override
    public void onDisable() {
        // Cuando el servidor se apaga o desactiva el plugin
        getLogger().info(ChatColor.RED + "[PLUGINTEST] Se desactivo correctamente");
    }
}
