package dev.rajce.ketchupMythicSpawnerDelay.listeners;

import dev.rajce.ketchupMythicSpawnerDelay.KetchupMythicSpawnerDelay;
import io.lumine.mythic.bukkit.MythicBukkit;
import io.lumine.mythic.core.spawning.spawners.MythicSpawner;
import io.lumine.mythic.core.spawning.spawners.SpawnerManager;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class EntityDeathListener implements Listener {


    private final KetchupMythicSpawnerDelay plugin;

    private final Map<String,Integer> cycles = new ConcurrentHashMap<>();

    public EntityDeathListener(KetchupMythicSpawnerDelay plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onEntityDeath(EntityDeathEvent event){


        SpawnerManager spawnerManager = MythicBukkit.inst().getSpawnerManager();

        for(MythicSpawner spawner: spawnerManager.getSpawners()){

            if(!spawner.getAssociatedMobs().contains(event.getEntity().getUniqueId()))continue;

            ConfigurationSection section = plugin.getConfig().getConfigurationSection("spawners");

            if(section==null)return;

            if(section.contains(spawner.getName())&&plugin.getConfig().getBoolean("spawners."+spawner.getName()+".enable")) {
                spawnMythicMobWithDelayFromConfig(spawner,plugin.getConfig().getBoolean("spawners."+spawner.getName()+".enable-spawning-in-delay",false));

                return;
            }

        }

    }


    public void spawnMythicMobWithDelayFromConfig(MythicSpawner spawner,boolean spawningInDelay){

        int delay = plugin.getConfig().getInt("spawners."+spawner.getName()+".delay");
        int mobsPerSpawn = spawner.getMobsPerSpawn();
        if(!spawningInDelay)spawner.Disable();

        cycles.put(spawner.getName(),cycles.getOrDefault(spawner.getName(),0));
        cycles.put(spawner.getName(),cycles.get(spawner.getName())+1);

        Bukkit.getScheduler().runTaskLater(plugin,()->{
            if(!spawningInDelay)spawner.Enable();
            cycles.put(spawner.getName(),cycles.get(spawner.getName())-1);


            spawner.setMobsPerSpawn(1);
            spawner.Spawn();
            spawner.setMobsPerSpawn(mobsPerSpawn);

            Bukkit.getScheduler().runTaskLater(plugin,()->{
                if(cycles.get(spawner.getName())>0&&!spawningInDelay){
                    spawner.Disable();
                }
            },5);


        },delay* 20L);

    }






}
