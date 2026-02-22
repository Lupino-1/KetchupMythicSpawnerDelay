package dev.rajce.ketchupMythicSpawnerDelay;

import io.lumine.mythic.bukkit.MythicBukkit;
import io.lumine.mythic.core.spawning.spawners.MythicSpawner;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class Maincompleter implements TabCompleter {

    private final KetchupMythicSpawnerDelay plugin;

    public Maincompleter(KetchupMythicSpawnerDelay plugin) {
        this.plugin = plugin;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String  [] strings) {

        List<String> result = new ArrayList<>();
        if(!commandSender.hasPermission("ketchupmythicspawnerdelay.admin"))return null;

        if (strings.length==1){
            result.add("setspawnerdelay");
            result.add("reload");
            result.add("enabledelay");
            result.add("disabledelay");
            result.add("spawningindelayon");
            result.add("spawningindelayoff");

            return result;
        }

        if (strings.length==2){
            if(strings[0].equalsIgnoreCase("setspawnerdelay")) {
                for (MythicSpawner spawner : MythicBukkit.inst().getSpawnerManager().getSpawners()) {
                    result.add(spawner.getName());
                }
            }else {
                if(strings[0].equalsIgnoreCase("reload")) return null;
                return plugin.getConfig().getConfigurationSection("spawners").getKeys(false).stream().toList();

            }



            return result;
        }
        if (strings.length==3){

            result.add("<delay>");



            return result;
        }






        return null;
    }
}
