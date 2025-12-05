package fr.washarcraft.arakeri10.wahsarjobs.data.serializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.washarcraft.arakeri10.wahsarjobs.data.interaction.InteractionList;

public class InteractionListSerializer {

    private final Gson gson;

    public InteractionListSerializer(){
        this.gson = createGsonInstance();
    }

    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()
                .serializeNulls()
                .disableHtmlEscaping()
                .create();
    }

    public String serialize(InteractionList interaction){
        return this.gson.toJson(interaction);
    }

    public InteractionList deserialize(String json){
        return this.gson.fromJson(json, InteractionList.class);
    }
}
