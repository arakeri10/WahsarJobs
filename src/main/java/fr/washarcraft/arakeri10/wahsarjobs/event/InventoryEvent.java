package fr.washarcraft.arakeri10.wahsarjobs.event;

import fr.washarcraft.arakeri10.wahsarjobs.WahsarJobs;
import fr.washarcraft.arakeri10.wahsarjobs.types.MetaData;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.metadata.MetadataValue;

import java.util.Objects;

public class InventoryEvent implements Listener {

    private final WahsarJobs plugin;

    public InventoryEvent(WahsarJobs plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (event.getView().getTitle().equals("New Interaction")) {
            if (event.getCurrentItem() == null) return;
            Player player = (Player) event.getWhoClicked();
            event.setCancelled(true);
            switch (Objects.requireNonNull(event.getCurrentItem().getItemMeta()).getDisplayName()){
                case "§aEdit the interaction's name":
                    this.plugin.getNewInteractionName().put(player.getUniqueId(), "test");
                    player.giveExpLevels(1);
                    player.openInventory(this.plugin.getInventoryManager().getEditInteractionNameInventory());
                    break;
                case "§aEdit the interaction's tool type":
                    break;
                case "§aEdit the interaction's result drop":
                    break;
                case "§aEdit the interaction's result xp":
                    break;
                case "§aEdit the interaction's replace block":
                    break;
                case "§aAugment the quantity of the result drop":
                    break;
                case "§aDiminish the quantity of the result drop":
                    break;
                case "§aValidate the interaction":
                    break;
                case "§aCancel the interaction":
                    break;
                default:
                    break;
            }
        } else if (event.getView().getTitle().equals("Edit the interaction's name")) {
            event.setCancelled(true);
            this.plugin.getLogger().info(!event.getSlotType().equals(InventoryType.SlotType.RESULT) ? null : event.getClickedInventory().getItem(2).getItemMeta().getDisplayName());
            if (event.getCurrentItem() == null || Objects.requireNonNull(event.getCurrentItem().getItemMeta()).getDisplayName().equals("§a")) return;
            this.plugin.getNewInteractionName().put((event.getWhoClicked()).getUniqueId(), Objects.requireNonNull(event.getCurrentItem().getItemMeta()).getDisplayName());
            this.plugin.getLogger().info(this.plugin.getNewInteractionName().get((event.getWhoClicked()).getUniqueId()));

        }

    }
}
