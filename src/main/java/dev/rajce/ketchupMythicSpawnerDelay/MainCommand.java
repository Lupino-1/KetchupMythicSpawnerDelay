package dev.rajce.ketchupMythicSpawnerDelay;

import dev.rajce.ketchupMythicSpawnerDelay.managers.MessageManager;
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
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] args) {

        if(!sender.hasPermission("ketchupmythicspawnerdelay.admin"))return true;

        if (args.length < 1) {

            return true;
        }

        switch (args[0].toLowerCase()){

            case "setspawnerdelay":

                if (args.length < 3) {
                    sender.sendMessage(messageManager.translateColors("&cUsage /ketchupstats createstat <statName>"));
                    return true;
                }

                try{
                    int value = Integer.parseInt(args[2]);
                    plugin.getConfig().set("spawners."+args[1]+".delay",value);
                    plugin.saveConfig();



                }catch (Exception e){



                }

                return true;


            case "reload":
                try {
                    plugin.reloadConfig();
                    sender.sendMessage(plugin.getMessageManager().translateColors("&aPlugin successfully reloaded"));
                    return true;
                } catch (Exception e) {
                    sender.sendMessage(ChatColor.RED + "An error occurred while reloading configuration.");
                    e.printStackTrace();
                }

                return true;
        }







        return true;
    }
}
