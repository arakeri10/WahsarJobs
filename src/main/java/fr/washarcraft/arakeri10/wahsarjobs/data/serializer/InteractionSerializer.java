package fr.washarcraft.arakeri10.wahsarjobs.data.serializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.washarcraft.arakeri10.wahsarjobs.data.interaction.Interaction;

public class InteractionSerializer {


    private final Gson gson;

    public InteractionSerializer(){
        this.gson = createGsonInstance();
    }

    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()
                .serializeNulls()
                .disableHtmlEscaping()
                .create();
    }

    public String serialize(Interaction interaction){
        return this.gson.toJson(interaction);
    }

    public Interaction deserialize(String json){
        return this.gson.fromJson(json, Interaction.class);
    }
}
