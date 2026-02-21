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

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String  [] strings) {

        List<String> result = new ArrayList<>();
        if(!commandSender.hasPermission("ketchupmythicspawnerdelay.admin"))return null;

        if (strings.length==1){
            result.add("setspawnerdelay");
            result.add("reload");
            result.add("enable");
            result.add("disable");
            return result;
        }

        if (strings.length==2){

            for(MythicSpawner spawner:MythicBukkit.inst().getSpawnerManager().getSpawners()){
                result.add(spawner.getName());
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
