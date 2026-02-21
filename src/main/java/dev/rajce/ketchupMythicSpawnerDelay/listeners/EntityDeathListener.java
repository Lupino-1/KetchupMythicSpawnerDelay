package dev.rajce.ketchupMythicSpawnerDelay.listeners;

import dev.rajce.ketchupMythicSpawnerDelay.KetchupMythicSpawnerDelay;
import io.lumine.mythic.bukkit.MythicBukkit;
import io.lumine.mythic.core.spawning.spawners.MythicSpawner;
import io.lumine.mythic.core.spawning.spawners.SpawnerManager;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;

public class EntityDeathListener implements Listener {


    private final KetchupMythicSpawnerDelay plugin;

    public EntityDeathListener(KetchupMythicSpawnerDelay plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onEntityDeath(EntityDeathEvent event){

        SpawnerManager spawnerManager = MythicBukkit.inst().getSpawnerManager();

        for(MythicSpawner spawner: spawnerManager.getSpawners()){

            if(spawner.getAssociatedMobs().contains(event.getEntity().getUniqueId())){


                return;
            }
        }




    }


    public void spawnMythicMobWithDelayFromConfig(MythicSpawner spawner){

        Bukkit.getScheduler().runTaskLater(plugin,()->{






        },plugin.getConfig().getInt("spawners."+spawner.getName()+".delay")* 20L);







    }






}
