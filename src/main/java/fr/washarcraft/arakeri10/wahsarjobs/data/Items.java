package fr.washarcraft.arakeri10.wahsarjobs.data;

import fr.washarcraft.arakeri10.wahsarjobs.WahsarJobs;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class Items {
    private final ItemStack Decoration = new ItemBuilder(Material.WHITE_STAINED_GLASS_PANE)
            .setDisplayName(" ")
            .addItemFlag(ItemFlag.HIDE_ATTRIBUTES)
            .addItemFlag(ItemFlag.HIDE_ENCHANTS)
            .addEnchantment(Enchantment.DURABILITY, 1)
            .build();

    private final ItemStack Air = new ItemBuilder(Material.AIR).build();

    private final ItemStack InteractionName = new ItemBuilder(Material.NAME_TAG)
            .setDisplayName("§aEdit the interaction's name")
            .build();
    private final ItemStack InteractionNameEdit = new ItemBuilder(Material.NAME_TAG)
            .setDisplayName("§a")
            .build();

    private final ItemStack InteractionItemType = new ItemBuilder(Material.NAME_TAG)
            .setDisplayName("§aEdit the interaction's tool type")
            .build();

    private final ItemStack InteractionItemBlock = new ItemBuilder(Material.BARRIER)
            .setDisplayName("§aEdit the interaction's result drop")
            .build();

    private final ItemStack InteractionItemXp = new ItemBuilder(Material.EXPERIENCE_BOTTLE)
            .setDisplayName("§aEdit the interaction's result xp")
            .build();

    private final ItemStack InteractionReplaceBlock = new ItemBuilder(Material.STONE)
            .setDisplayName("§aEdit the interaction's replace block")
            .build();

    private final ItemStack InteractionAddQuantity = new ItemBuilder(Material.GREEN_STAINED_GLASS_PANE)
            .setDisplayName("§aAugment the quantity of the result drop")
            .build();

    private final ItemStack InteractionRemoveQuantity = new ItemBuilder(Material.RED_STAINED_GLASS_PANE)
            .setDisplayName("§aDiminish the quantity of the result drop")
            .build();

    private final ItemStack InteractionValid = new ItemBuilder(Material.GREEN_STAINED_GLASS_PANE)
            .setDisplayName("§aValidate the interaction")
            .build();

    private final ItemStack InteractionCancel = new ItemBuilder(Material.RED_STAINED_GLASS_PANE)
            .setDisplayName("§aCancel the interaction")
            .build();

    private final ItemStack InteractionStick = new ItemBuilder(Material.STICK)
            .setDisplayName("§aConfig Stick")
            .setLore(new ArrayList<>(List.of("§aRight click on a block to add it to the config", "§aLeft click on a block to remove it from the config")))
            .build();

    private final ItemStack ConfigModeLeave = new ItemBuilder(Material.BARRIER)
            .setDisplayName("§aLeave the config mode")
            .build();


    public ItemStack getDecorationItem() {
        return Decoration;
    }
    public ItemStack getAirItem() {
        return Air;
    }

    public ItemStack getInteractionNameItem() {
        return InteractionName;
    }

    public ItemStack getInteractionItemTypeItem() {
        return InteractionItemType;
    }

    public ItemStack getInteractionItemBlock() {
        return InteractionItemBlock;
    }

    public ItemStack getInteractionItemXp() {
        return InteractionItemXp;
    }

    public ItemStack getInteractionReplaceBlock() {
        return InteractionReplaceBlock;
    }

    public ItemStack getInteractionAddQuantity() {
        return InteractionAddQuantity;
    }

    public ItemStack getInteractionRemoveQuantity() {
        return InteractionRemoveQuantity;
    }

    public ItemStack getInteractionValid() {
        return InteractionValid;
    }

    public ItemStack getInteractionCancel() {
        return InteractionCancel;
    }

    public ItemStack getInteractionNameEdit() {
        return InteractionNameEdit;
    }

    public ItemStack getInteractionStick() {
        return InteractionStick;
    }

    public ItemStack getConfigModeLeave() {
        return ConfigModeLeave;
    }



}
