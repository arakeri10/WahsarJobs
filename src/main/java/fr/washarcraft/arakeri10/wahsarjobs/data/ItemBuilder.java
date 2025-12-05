package fr.washarcraft.arakeri10.wahsarjobs.data;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ItemBuilder - A simple class to create items with less code
 * @version 1.0
 * @author Djnebertoze
 */
public class ItemBuilder {
    private final ItemStack itemStack;
    private final ItemMeta itemMeta;
    private Material material;
    private int amount = 1;
    private String displayName;
    private final List<String> lore = new ArrayList<>();
    private final Map<Enchantment, Integer> enchantments = new HashMap<>();
    private final List<ItemFlag> itemFlags = new ArrayList<>();
    private int damage = 0;

    public ItemBuilder(Material material) {
        this.material = material;
        this.itemStack = new ItemStack(material);
        this.itemMeta = itemStack.getItemMeta();
    }

    public ItemBuilder setDisplayName(String displayName) {
        this.displayName = displayName;
        this.itemMeta.setDisplayName(displayName);
        return this;
    }

    public ItemBuilder setLore(List<String> lore) {
        this.lore.clear();
        this.lore.addAll(lore);
        this.itemMeta.setLore(lore);
        return this;
    }

    public ItemBuilder addLore(String lore) {
        this.lore.add(lore);
        this.itemMeta.setLore(this.lore);
        return this;
    }

    public ItemBuilder setAmount(int amount) {
        this.amount = amount;
        this.itemStack.setAmount(amount);
        return this;
    }

    public ItemBuilder setMaterial(Material material) {
        this.material = material;
        this.itemStack.setType(material);
        return this;
    }

    public ItemBuilder setDamage(int damage) {
        this.damage = damage;
        this.itemStack.setDurability((short) damage);
        return this;
    }

    public ItemBuilder addEnchantment(Enchantment enchantment, int level) {
        this.enchantments.put(enchantment, level);
        this.itemMeta.addEnchant(enchantment, level, true);
        return this;
    }

    public ItemBuilder addItemFlag(ItemFlag itemFlag) {
        this.itemFlags.add(itemFlag);
        this.itemMeta.addItemFlags(itemFlag);
        return this;
    }

    public ItemStack build() {
        this.itemStack.setItemMeta(this.itemMeta);
        return this.itemStack;
    }

    public Material getMaterial() {
        return material;
    }

    public int getAmount() {
        return amount;
    }

    public String getDisplayName() {
        return displayName;
    }

    public List<String> getLore() {
        return lore;
    }

    public Map<Enchantment, Integer> getEnchantments() {
        return enchantments;
    }

    public List<ItemFlag> getItemFlags() {
        return itemFlags;
    }

    public int getDamage() {
        return damage;
    }

    public ItemStack getItemStack() {
        return itemStack;
    }

    public ItemMeta getItemMeta() {
        return itemMeta;
    }



}
