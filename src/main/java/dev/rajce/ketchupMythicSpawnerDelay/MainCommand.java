package dev.rajce.ketchupMythicSpawnerDelay;

import dev.rajce.ketchupMythicSpawnerDelay.managers.MessageManager;
import io.lumine.mythic.bukkit.MythicBukkit;
import io.lumine.mythic.core.spawning.spawners.MythicSpawner;
import io.lumine.mythic.core.spawning.spawners.SpawnerManager;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.jetbrains.annotations.NotNull;

public class MainCommand implements CommandExecutor {


    private final KetchupMythicSpawnerDelay plugin;

    private final MessageManager messageManager;


    public MainCommand(KetchupMythicSpawnerDelay plugin) {
        this.plugin = plugin;
        messageManager = plugin.getMessageManager();
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {

        if(!sender.hasPermission("ketchupmythicspawnerdelay.admin"))return true;

        if (args.length < 1) {

            return true;
        }

        switch (args[0].toLowerCase()){

            case "setspawnerdelay":

                if (args.length < 3) {
                    messageManager.sendMessage(sender,"&cUsage /ketchupmythicspawnerdelay setspawnerdelay <spawnerName> <delay>");
                    return true;
                }

                if(!isSpawner(args[1]))return true;

                try{
                    int value = Integer.parseInt(args[2]);
                    plugin.getConfig().set("spawners."+args[1]+".delay",value);
                    plugin.getConfig().set("spawners."+args[1]+".enable-spawning-in-delay",false);
                    plugin.getConfig().set("spawners."+args[1]+".enable",true);
                    plugin.saveConfig();
                    messageManager.sendMessage(sender,"&aSuccessfully set spawner delay to "+value+".");
                }catch (Exception e){

                }

                return true;

            case "enable":

                if (args.length < 2) {
                    messageManager.sendMessage(sender ,"&cUsage /ketchupmythicspawnerdelay enable <spawnerName>");
                    return true;
                }

                if(!isSpawner(args[1]))return true;
                messageManager.sendMessage(sender,"&aSuccessfully enabled spawner "+args[1]+".");
                plugin.getConfig().set("spawners."+args[1]+".enable",true);
                plugin.saveConfig();
                return true;

            case "disable":

                if (args.length < 2) {
                    messageManager.sendMessage(sender,"&cUsage /ketchupmythicspawnerdelay disable <spawnerName>");
                    return true;
                }

                if(!isSpawner(args[1]))return true;
                messageManager.sendMessage(sender,"&aSuccessfully disabled spawner "+args[1]+".");
                plugin.getConfig().set("spawners."+args[1]+".enable",false);
                plugin.saveConfig();
                return true;

            case "reload":
                try {
                    plugin.reloadConfig();
                    messageManager.sendMessage(sender,"&aPlugin successfully reloaded");
                    return true;
                } catch (Exception e) {
                    messageManager.sendMessage(sender, "An error occurred while reloading configuration.");
                    e.printStackTrace();
                }

                return true;
        }







        return true;
    }


    public boolean isSpawner(String string){

        SpawnerManager spawnerManager = MythicBukkit.inst().getSpawnerManager();
        MythicSpawner spawner = spawnerManager.getSpawnerByName(string);

        if(spawner==null)return false;
        return true;
    }
}
