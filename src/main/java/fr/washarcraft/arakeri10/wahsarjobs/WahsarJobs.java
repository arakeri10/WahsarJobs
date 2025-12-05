package fr.washarcraft.arakeri10.wahsarjobs;

import app.ashcon.intake.bukkit.BukkitIntake;
import app.ashcon.intake.bukkit.graph.BasicBukkitCommandGraph;
import app.ashcon.intake.fluent.DispatcherNode;
import fr.washarcraft.arakeri10.wahsarjobs.commands.InteractionCommands;
import fr.washarcraft.arakeri10.wahsarjobs.commands.TestCommand;
import fr.washarcraft.arakeri10.wahsarjobs.data.Items;
import fr.washarcraft.arakeri10.wahsarjobs.data.WahsarJobsLoop;
import fr.washarcraft.arakeri10.wahsarjobs.data.fileManager.JsonManager;
import fr.washarcraft.arakeri10.wahsarjobs.data.interaction.Interaction;
import fr.washarcraft.arakeri10.wahsarjobs.data.interaction.InteractionList;
import fr.washarcraft.arakeri10.wahsarjobs.data.inventory;
import fr.washarcraft.arakeri10.wahsarjobs.data.mode.ConfigMode;
import fr.washarcraft.arakeri10.wahsarjobs.data.module.MoreModule;
import fr.washarcraft.arakeri10.wahsarjobs.data.serializer.*;
import fr.washarcraft.arakeri10.wahsarjobs.event.InventoryEvent;
import fr.washarcraft.arakeri10.wahsarjobs.event.PlayerDestroyeEvent;
import org.bukkit.World;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.UUID;


public final class WahsarJobs extends JavaPlugin {

    private Items ItemsManager;
    private inventory inventoryManager;

    private InteractionList interactionList;
    private ConfigMode ConfigMode;

    private final HashMap<UUID, ItemStack[]> playersInventory = new HashMap<>();
    private final HashMap<UUID, Interaction> playersInteraction = new HashMap<>();
    private final HashMap<UUID, String> NewInteractionName = new HashMap<>();
    private File directory;
    private ItemsSeralizer itemSerializer;
    private InteractionListSerializer interactionListSerializer;

    private InteractionSerializer interactionSerializer;

    private JsonManager jsonManager;

    private HashMap<String, Integer> LastInteractUsed;

    private HashMap<String, String> ReplacedBlock;

    private HashMapSerializer HashMapSerializer;


    @Override
    public void onEnable() {

        getServer().getPluginManager().registerEvents(new InventoryEvent(this), this);
        getServer().getPluginManager().registerEvents(new PlayerDestroyeEvent(this), this);
        getServer().getPluginManager().registerEvents(new ConfigMode(this), this);


        this.ItemsManager = new Items();
        this.inventoryManager = new inventory(this);
        this.ConfigMode = new ConfigMode(this);
        this.directory = new File("wahsarcraft", "jobs");
        this.interactionListSerializer = new InteractionListSerializer();
        this.interactionSerializer = new InteractionSerializer();
        this.HashMapSerializer = new HashMapSerializer();
        this.itemSerializer = new ItemsSeralizer();
        this.jsonManager = new JsonManager(this);
        this.LastInteractUsed = new HashMap<>();
        this.ReplacedBlock = new HashMap<>();
        if(!this.directory.exists()) {
            this.directory.mkdirs();

        }

        if(!new File(this.getDirectory(), "interactions/List").exists()) {
            new File(this.getDirectory(), "interactions/List").mkdirs();
        }

         if (new File(this.getDirectory(), "interactions/InteractionsList.json").exists()){
             this.interactionList = this.interactionListSerializer.deserialize(this.jsonManager.loadContent(new File(this.getDirectory(), "interactions/InteractionsList.json")));
         } else {
                this.interactionList = new InteractionList(new HashMap<>(), new HashMap<>());
                this.getJsonManager().save(new File(this.getDirectory(), "interactions/InteractionsList.json"), this.interactionListSerializer.serialize(this.interactionList));
         }

         if(new File(this.getDirectory(), "interactions/ReplacedBlock.json").exists()){
             String str = this.jsonManager.loadContent(new File(this.getDirectory(), "interactions/ReplacedBlock.json"));
             this.ReplacedBlock = this.HashMapSerializer.deserialize(str);
             this.ReplacedBlock.forEach((key, value) -> {
                 String coord = key.split(";;")[1];
                 World world = this.getServer().getWorld(key.split(";;")[0]);
                 world.setBlockData(
                         Integer.parseInt(coord.split(";")[0]),
                         Integer.parseInt(coord.split(";")[1]),
                         Integer.parseInt(coord.split(";")[2]),
                         this.getServer().createBlockData(value.split(";")[0]));
                 new File(this.getDirectory(), "interactions/ReplacedBlock.json").delete();
             });

         } else {
             this.ReplacedBlock = new HashMap<>();
         }



        BasicBukkitCommandGraph cmdGraph = new BasicBukkitCommandGraph();
        cmdGraph.getBuilder().getInjector().install(new MoreModule());

        DispatcherNode Test = cmdGraph.getRootDispatcherNode().registerNode("WahsarTest");
        Test.registerCommands(new TestCommand(this));
        DispatcherNode AdminJobs = cmdGraph.getRootDispatcherNode().registerNode("WahsarJobsAdmin");
        DispatcherNode Jobs = cmdGraph.getRootDispatcherNode().registerNode("WahsarJobs");

        AdminJobs.registerCommands(new InteractionCommands(this));

        BukkitIntake bukkitIntake = new BukkitIntake(this, cmdGraph);
        bukkitIntake.register();

        WahsarJobsLoop loop = new WahsarJobsLoop(this);
        loop.runTaskTimer(this, 0, 20);

    }

    @Override
    public void onDisable() {
        File file = new File(this.getDirectory(), "interactions/ReplacedBlock.json");
        this.getJsonManager().save(file, this.HashMapSerializer.serialize(this.ReplacedBlock));
    }

    public Items getItemsManager() {
        return this.ItemsManager;
    }

    public inventory getInventoryManager() {
        return this.inventoryManager;
    }

    public InteractionList getInteractionList() {
        return this.interactionList;
    }

    public ConfigMode getConfigModeManager() {
        return this.ConfigMode;
    }

    public HashMap<UUID, ItemStack[]> getPlayersInventory() {
        return this.playersInventory;
    }

    public HashMap<UUID, Interaction> getPlayersInteraction() {
        return this.playersInteraction;
    }

    public File getDirectory() {
        return this.directory;
    }

    public ItemsSeralizer getItemSerializer() {
        return this.itemSerializer;
    }

    public InteractionSerializer getInteractionSerializer() {
        return this.interactionSerializer;
    }

    public InteractionListSerializer getInteractionListSerializer() {
        return this.interactionListSerializer;
    }

    public JsonManager getJsonManager() {
        return this.jsonManager;
    }

    public void ClearInteractList(){
        this.interactionList.clear();
        this.jsonManager.save(new File(this.directory, "interactions/interactionsList.json"), this.interactionListSerializer.serialize(this.interactionList));
    }

    public void onTick(){
        try{
            for (String key : this.LastInteractUsed.keySet()){
                int time = LastInteractUsed.get(key);
                if (time <= 0){
                    String coord = key.split(":")[1];
                    String coordinates = coord.split(";;")[1];
                    World world = this.getServer().getWorld(coord.split(";;")[0]);
                    world.setBlockData(
                            Integer.parseInt(coordinates.split(";")[0]),
                            Integer.parseInt(coordinates.split(";")[1]),
                            Integer.parseInt(coordinates.split(";")[2]),
                            this.getServer().createBlockData(this.ReplacedBlock.get(coord).split(";")[0]));
                    this.getReplacedBlock().remove(coord);
                    LastInteractUsed.remove(key);
                } else {
                    LastInteractUsed.put(key, time - 1);
                }
            }
        } catch (ConcurrentModificationException e){
            // Ignore
        } catch (Exception e){
            e.printStackTrace();
        }

    }

    public HashMap<String, Integer> getLastInteractUsed() {
        return LastInteractUsed;
    }

    public HashMap<String, String> getReplacedBlock() {
        return ReplacedBlock;
    }

    public HashMap<UUID, String> getNewInteractionName() {
        return NewInteractionName;
    }
}
