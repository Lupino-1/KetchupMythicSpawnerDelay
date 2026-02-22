package dev.rajce.ketchupMythicSpawnerDelay;

import dev.rajce.ketchupMythicSpawnerDelay.listeners.EntityDeathListener;
import dev.rajce.ketchupMythicSpawnerDelay.managers.MessageManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public final class KetchupMythicSpawnerDelay extends JavaPlugin {

    private MessageManager messageManager;
    @Override
    public void onEnable() {
        // Plugin startup logic
        saveDefaultConfig();
        messageManager = new MessageManager(this);
        getServer().getPluginManager().registerEvents(new EntityDeathListener(this),this);
        getCommand("ketchupmythicspawnerdelay").setExecutor(new MainCommand(this));
        getCommand("ketchupmythicspawnerdelay").setTabCompleter(new Maincompleter(this));

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public MessageManager getMessageManager() {
        return messageManager;
    }
}
