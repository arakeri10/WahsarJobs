package fr.washarcraft.arakeri10.wahsarjobs.data.serializer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.HashMap;
import java.util.List;

public class HashMapSerializer {

    private final Gson gson;

    public HashMapSerializer(){
        this.gson = createGsonInstance();
    }

    private Gson createGsonInstance(){
        return new GsonBuilder()
                .setPrettyPrinting()
                .serializeNulls()
                .disableHtmlEscaping()
                .create();
    }

    public String serialize(HashMap<String, String> interaction){
        return this.gson.toJson(interaction);
    }

    public HashMap<String, String> deserialize(String json){
        return this.gson.fromJson(json, HashMap.class);
    }
}
