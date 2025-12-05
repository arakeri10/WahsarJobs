package fr.washarcraft.arakeri10.wahsarjobs.data.interaction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;


public class InteractionList {

    private HashMap<String, String> coordinates;
    private HashMap<String, List<String>> interactions;

    public InteractionList(HashMap<String, String> coordinates, HashMap<String, List<String>> interactions) {
        this.coordinates = coordinates;
        this.interactions = interactions;
    }

    public void put(String interaction, String coordinates) {
        if (!this.coordinates.containsKey(coordinates)) {
            this.coordinates.put(coordinates, interaction);
        }
        if (this.interactions.containsKey(interaction)) {
            if (!this.interactions.get(interaction).contains(coordinates)) this.interactions.get(interaction).add(coordinates);
        } else {
            List<String> list = new ArrayList<>();
            list.add(coordinates);
            this.interactions.put(interaction, list);
        }
    }

    public void remove(String interaction, String coordinates) {
        if (this.interactions.containsKey(interaction) && this.interactions.get(interaction).contains(coordinates)) {
            this.interactions.get(interaction).remove(coordinates);
            this.coordinates.remove(coordinates);
        }

        if (this.interactions.containsKey(interaction) && this.interactions.get(interaction).isEmpty()) {
            this.interactions.remove(interaction);
        }
    }

    public void remove(String coordinates){
        if (this.coordinates.containsKey(coordinates)){
            String interaction = this.coordinates.get(coordinates);
            this.coordinates.remove(coordinates);
            this.interactions.get(interaction).remove(coordinates);
            if (this.interactions.get(interaction).isEmpty()){
                this.interactions.remove(interaction);
            }
        }
    }

    public boolean containsCoord(String coordinates) {
        AtomicBoolean has = new AtomicBoolean(false);
        this.interactions.values().forEach(list -> {if (list.contains(coordinates)) has.set(true);});

        return this.coordinates.containsKey(coordinates) && has.get();
    }

    public boolean containsName(String name) {
        return this.coordinates.containsValue(name) && this.interactions.containsKey(name);
    }

    public String getInteractionByCoord(String coordinates) {
        return this.coordinates.get(coordinates);
    }

    public String getInteractionByName(String name) {
        return this.interactions.keySet().stream().filter(interaction -> interaction.equals(name)).findFirst().orElse(null);
    }

    public void clear(){
        this.coordinates = new HashMap<>();
        this.interactions = new HashMap<>();
    }
    public HashMap<String, List<String>> getInteractions() {
        return interactions;
    }

    public HashMap<String, String> getCoordinates() {
        return coordinates;
    }
}
