package fr.washarcraft.arakeri10.wahsarjobs.data;

import fr.washarcraft.arakeri10.wahsarjobs.WahsarJobs;
import org.bukkit.scheduler.BukkitRunnable;

public class WahsarJobsLoop extends BukkitRunnable {

    private final WahsarJobs plugin;

    public WahsarJobsLoop(WahsarJobs plugin) {
        this.plugin = plugin;
    }


    @Override
    public void run() {
        // Run every 20 ticks (1 second)
        this.plugin.onTick();

    }
}
