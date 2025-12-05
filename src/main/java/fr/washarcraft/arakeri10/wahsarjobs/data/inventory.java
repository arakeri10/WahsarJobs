package fr.washarcraft.arakeri10.wahsarjobs.data;

import fr.washarcraft.arakeri10.wahsarjobs.WahsarJobs;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;

public class inventory {

    private final WahsarJobs plugin;

    private Inventory InteractionInventory(){
        final Inventory InteractionInventory = this.plugin.getServer().createInventory(null, 45, "New Interaction");
        for(int i = 0; i < InteractionInventory.getSize(); i++) {
            InteractionInventory.setItem(i, this.plugin.getItemsManager().getDecorationItem());
        }
        InteractionInventory.setItem(10, this.plugin.getItemsManager().getInteractionNameItem());
        InteractionInventory.setItem(12, this.plugin.getItemsManager().getInteractionItemTypeItem());
        InteractionInventory.setItem(14, this.plugin.getItemsManager().getInteractionItemBlock());
        InteractionInventory.setItem(16, this.plugin.getItemsManager().getInteractionItemXp());

        InteractionInventory.setItem(28, this.plugin.getItemsManager().getInteractionReplaceBlock());
        InteractionInventory.setItem(31, this.plugin.getItemsManager().getInteractionRemoveQuantity());
        InteractionInventory.setItem(33, this.plugin.getItemsManager().getInteractionAddQuantity());
        InteractionInventory.setItem(44, this.plugin.getItemsManager().getInteractionValid());
        InteractionInventory.setItem(36, this.plugin.getItemsManager().getInteractionCancel());
        return InteractionInventory;
    }

    private Inventory EditInteractionNameInventory(){
        final Inventory EditInteractionNameInventory = this.plugin.getServer().createInventory(null, InventoryType.ANVIL, "Edit the interaction's name");
        EditInteractionNameInventory.setItem(0, this.plugin.getItemsManager().getInteractionNameEdit());
        return EditInteractionNameInventory;
    }


    public inventory(WahsarJobs plugin) {
        this.plugin = plugin;
    }

    public Inventory getNewInteractionInventory() {

        return InteractionInventory();
    }

    public Inventory getEditInteractionNameInventory() {
        return EditInteractionNameInventory();
    }
}
