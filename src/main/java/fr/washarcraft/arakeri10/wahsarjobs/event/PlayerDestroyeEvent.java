package fr.washarcraft.arakeri10.wahsarjobs.event;

import fr.washarcraft.arakeri10.wahsarjobs.WahsarJobs;
import fr.washarcraft.arakeri10.wahsarjobs.data.interaction.Interaction;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

import java.io.File;
import java.util.HashMap;

public class PlayerDestroyeEvent implements Listener {

    private final WahsarJobs plugin;

    public PlayerDestroyeEvent(WahsarJobs plugin){
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerDestroyBlock(BlockBreakEvent event){

        Player player = event.getPlayer();
        Block block = event.getBlock();
        World world = block.getWorld();
        String coord = world.getName() + ";;" + block.getX() + ";" + block.getY() + ";" + block.getZ();
        if(!this.plugin.getConfigModeManager().isInConfigMode(player) && this.plugin.getInteractionList().containsCoord(coord)){
            event.setCancelled(true);
            HashMap<String, Integer> LastInteract = this.plugin.getLastInteractUsed();

            String InteractionName = this.plugin.getInteractionList().getInteractionByCoord(coord);
            File InteractionFile = new File(this.plugin.getDirectory(), "interactions/List/" + InteractionName + ".json");
            Interaction interaction = this.plugin.getInteractionSerializer().deserialize(this.plugin.getJsonManager().loadContent(InteractionFile));
            if (!interaction.getToolType().equals("none") && !player.getInventory().getItemInMainHand().getType().name().toLowerCase().contains(interaction.getToolType())){
                player.sendMessage(player.getInventory().getItemInMainHand().getType().name());
                player.sendMessage("§cVous devez utiliser un outil de type " + interaction.getToolType() + " pour récolter cette ressource.");
                return;
            }

            if(LastInteract.containsKey(interaction.getName() + ":" + coord)){
                player.sendMessage("§cVous devez attendre "+LastInteract.get(interaction.getName() + ":" + coord)+" secondes avant de pouvoir récolter à nouveau.");
                return;
            }
            player.sendMessage("§aVous avez obtenue " + interaction.getXp() + "xp pour le métier de " + interaction.getJobs());
            player.getInventory().addItem(this.plugin.getItemSerializer().FromBase64(interaction.getReward()));
            LastInteract.put(interaction.getName() + ":" + coord, interaction.getWaitTime());
            BlockData blockData = this.plugin.getServer().createBlockData("minecraft:" + interaction.getReplace());
            if (!this.plugin.getReplacedBlock().containsKey(coord)){
                this.plugin.getReplacedBlock().put(coord, block.getBlockData().getAsString() + ";" + blockData.getAsString());
            }

            world.setBlockData(block.getLocation(), blockData);

        }
    }
}
