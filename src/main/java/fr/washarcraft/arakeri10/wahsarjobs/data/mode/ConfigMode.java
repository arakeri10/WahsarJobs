package fr.washarcraft.arakeri10.wahsarjobs.data.mode;

import fr.washarcraft.arakeri10.wahsarjobs.WahsarJobs;
import fr.washarcraft.arakeri10.wahsarjobs.data.interaction.Interaction;
import fr.washarcraft.arakeri10.wahsarjobs.data.interaction.InteractionList;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;

import java.io.File;

public class ConfigMode implements Listener {


    private final WahsarJobs plugin;

    public ConfigMode(WahsarJobs plugin) {
        this.plugin = plugin;
    }

    public void EnterConfigMode(Player player, Interaction interaction) {
        this.plugin.getPlayersInventory().put(player.getUniqueId(), player.getInventory().getContents());
        this.plugin.getPlayersInteraction().put(player.getUniqueId(), interaction);
        player.getInventory().clear();
        player.getInventory().setItem(0, this.plugin.getItemsManager().getInteractionStick());
        player.getInventory().setItem(8, this.plugin.getItemsManager().getConfigModeLeave());
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();

        if (isInConfigMode(player)){
            event.setCancelled(true);
            if (event.getPlayer().getInventory().getItemInMainHand().equals(this.plugin.getItemsManager().getInteractionStick()) && event.getClickedBlock() != null) {
                String coord = player.getWorld().getName() + ";;" + event.getClickedBlock().getX() + ";" + event.getClickedBlock().getY() + ";" + event.getClickedBlock().getZ();
                InteractionList interactionList = this.plugin.getInteractionList();
                Interaction interaction = this.plugin.getPlayersInteraction().get(player.getUniqueId());
                String InteractionSerialized = this.plugin.getInteractionSerializer().serialize(interaction);

                if (event.getAction().equals(Action.LEFT_CLICK_BLOCK)){
                    if (interactionList.containsCoord(coord)) {
                        interactionList.remove(coord);
                    }
                    interactionList.put(interaction.getName(), coord);


                } else if (event.getAction().equals(Action.RIGHT_CLICK_BLOCK) && interactionList.containsCoord(coord)){
                    interactionList.remove(interaction.getName(), coord);
                    System.out.println(interaction.getName());
                    System.out.println(interactionList.getInteractions().get(interaction.getName()));
                    System.out.println(interactionList.containsName(interaction.getName()));
                    System.out.println(new File(this.plugin.getDirectory(), "interactions/List/" + interaction.getName() + ".json").exists());
                    if (!interactionList.containsCoord(coord)) {
                        new File(this.plugin.getDirectory(), "interactions/List/" + interaction.getName() + ".json").delete();
                    }
                }

                this.plugin.getJsonManager().save(new File(this.plugin.getDirectory(), "interactions/List/" + interaction.getName() + ".json"), InteractionSerialized);
                this.plugin.getJsonManager().save(new File(this.plugin.getDirectory(), "interactions/InteractionsList.json"), this.plugin.getInteractionListSerializer().serialize(this.plugin.getInteractionList()));

            } else if (event.getPlayer().getInventory().getItemInMainHand().equals(this.plugin.getItemsManager().getConfigModeLeave())) {
                leaveConfigMode(player);
            }
        }
    }

    @EventHandler
    public void onDropItem(PlayerDropItemEvent event){
        if (isInConfigMode(event.getPlayer())) event.setCancelled(true);
    }

    public boolean isInConfigMode(Player player) {
        return this.plugin.getPlayersInventory().containsKey(player.getUniqueId());
    }

    public void leaveConfigMode(Player player) {
        player.getInventory().clear();
        player.getInventory().setContents(this.plugin.getPlayersInventory().get(player.getUniqueId()));
        this.plugin.getPlayersInventory().remove(player.getUniqueId());
        this.plugin.getPlayersInteraction().remove(player.getUniqueId());
    }
}
