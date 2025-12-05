package fr.washarcraft.arakeri10.wahsarjobs.commands;

import app.ashcon.intake.Command;
import app.ashcon.intake.bukkit.parametric.annotation.Sender;
import fr.washarcraft.arakeri10.wahsarjobs.WahsarJobs;
import fr.washarcraft.arakeri10.wahsarjobs.data.module.Hand;
import fr.washarcraft.arakeri10.wahsarjobs.data.interaction.Interaction;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.io.File;

public class InteractionCommands {

    private final WahsarJobs plugin;

    public InteractionCommands(WahsarJobs plugin) {
        this.plugin = plugin;
    }

    @Command(
        aliases = {"create"},
        desc = "Create an interaction",
        usage = "[name] [jobs] [tool type] [xp] [wait time] [replace block]"
    )
    public void createInteraction(@Sender Player player, @Hand ItemStack itemStack, String name, String jobs, String toolType, float xp, int waittime, String replace) {
        if (itemStack == null) {
            player.sendMessage("§cYou must have an item in your hand");
            return;
        }
        player.sendMessage("§aYou have created an interaction named " + name +
                " for the jobs " + jobs + " require a " + toolType.replaceAll("_", " ") + " tool, give " + xp + " xp " +
                "and gives " + itemStack.getAmount() + " " + itemStack.getItemMeta().getDisplayName() +
                "with " + waittime + " second between two interaction and be replaced by " + replace);

        Interaction interaction = new Interaction(name.toLowerCase().replaceAll(" ", "_"), name,  toolType, jobs, this.plugin.getItemSerializer().ToBase64(itemStack), xp, waittime, replace);
        this.plugin.getConfigModeManager().EnterConfigMode(player, interaction);


        // player.openInventory(this.plugin.getInventoryManager().getNewInteractionInventory());
    }

    @Command(
        aliases = {"edit"},
        desc = "Edit an interaction"
    )
    public void editInteraction(@Sender Player player, String name) {
        if (!this.plugin.getInteractionList().containsName(name)) {
            player.sendMessage("§cThe interaction " + name + " doesn't exist");
            return;
        }
        Interaction interaction = this.plugin.getInteractionSerializer().deserialize(this.plugin.getJsonManager().loadContent(new File(this.plugin.getDirectory(), "interactions/List/" + name + ".json")));
        this.plugin.getConfigModeManager().EnterConfigMode(player, interaction);
    }

    @Command(
        aliases = {"delete"},
        desc = "Delete an interaction"
    )
    public void deleteInteraction(@Sender Player player, String name) {
        this.plugin.getInteractionList().remove(name);
        this.plugin.getJsonManager().save(new File(this.plugin.getDirectory(), "interactions/InteractionsList.json"), this.plugin.getInteractionListSerializer().serialize(this.plugin.getInteractionList()));
        player.sendMessage("§aThe interaction " + name + " has been deleted");

    }

    @Command(
        aliases = {"editName"},
        desc = "Edit an interaction"
    )
    public void editInteraction(@Sender Player player, String oldName, String newName) {
        Interaction interaction = this.plugin.getInteractionSerializer().deserialize(this.plugin.getInteractionList().getInteractionByName(oldName));
        interaction.setName(newName);
        this.plugin.getInteractionList().getInteractions().forEach((interactionName, coordinates) -> {
            if (interactionName.equals(newName)){
                coordinates.forEach(coord -> {
                    this.plugin.getInteractionList().remove(interactionName);
                    this.plugin.getInteractionList().put(interactionName, coord);
                });
            }
        });
        this.plugin.getInteractionList().getCoordinates().forEach((coordinates, interactionName) -> {
            if (interactionName.equals(newName)){
                this.plugin.getInteractionList().remove(coordinates);
                this.plugin.getInteractionList().put(coordinates, interactionName);
            }
        });
        this.plugin.getJsonManager().save(new File(this.plugin.getDirectory(), "interactions/InteractionsList.json"), this.plugin.getInteractionListSerializer().serialize(this.plugin.getInteractionList()));
        this.plugin.getJsonManager().save(new File(this.plugin.getDirectory(), "interactions/InteractionsList.json"), this.plugin.getInteractionListSerializer().serialize(this.plugin.getInteractionList()));
        this.plugin.getJsonManager().save(new File(this.plugin.getDirectory(), "interactions/List/" + oldName + ".json"), this.plugin.getInteractionSerializer().serialize(interaction));
        player.sendMessage("§aThe interaction " + oldName + " has been renamed to " + newName);


    }

    @Command(
        aliases = {"list"},
        desc = "List all interactions"
    )
    public void listInteraction(@Sender Player player) {
        String str = "Liste des interactions : \n";
        for (String name : this.plugin.getInteractionList().getInteractions().keySet()) {
            str += name + ",\n ";
        }
        player.sendMessage(str);

    }

    @Command(
            aliases = {"editReward"},
            desc = "Edit the reward of an interaction"
    )
    public void editReward(@Sender Player player, @Hand ItemStack itemStack, String name) {
        if(itemStack == null){
            player.sendMessage("§cYou must have an item in your hand");
            return;
        }
        Interaction interaction = this.plugin.getInteractionSerializer().deserialize(this.plugin.getInteractionList().getInteractionByName(name));
        interaction.setReward(this.plugin.getItemSerializer().ToBase64(itemStack));
        this.plugin.getJsonManager().save(new File(this.plugin.getDirectory(), "interactions/List/" + interaction.getName() + ".json"), this.plugin.getInteractionSerializer().serialize(interaction));
        player.sendMessage("§aThe reward of the interaction " + name + " has been changed to " + itemStack.getAmount() + " " + itemStack.getItemMeta().getDisplayName());

    }

    @Command(
            aliases = "clearInteractList",
            desc = "Clear the interaction list"
    )
    public void clearInteractList(@Sender Player player){
        this.plugin.ClearInteractList();
        player.sendMessage("§aThe interaction list has been cleared");
    }
}
