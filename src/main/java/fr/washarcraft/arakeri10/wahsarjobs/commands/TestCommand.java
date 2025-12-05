package fr.washarcraft.arakeri10.wahsarjobs.commands;

import app.ashcon.intake.Command;
import app.ashcon.intake.bukkit.parametric.annotation.Sender;
import fr.washarcraft.arakeri10.wahsarjobs.WahsarJobs;
import org.bukkit.entity.Player;

public class TestCommand {

    private final WahsarJobs plugin;

    public TestCommand(WahsarJobs plugin){
        this.plugin = plugin;
    }

    @Command(
            aliases = "test",
            desc = "test command"
    )
    public void test(@Sender Player player) {
        this.plugin.getLogger().info("Test command executed by " + player.getName());
        player.openInventory(this.plugin.getInventoryManager().getNewInteractionInventory());
    }
}
