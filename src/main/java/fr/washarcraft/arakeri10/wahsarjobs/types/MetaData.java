package fr.washarcraft.arakeri10.wahsarjobs.types;

import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public record MetaData(Object value) implements MetadataValue {

    @Nullable
    @Override
    public Object value() {
        return value;
    }

    @Override
    public int asInt() {
        return 0;
    }

    @Override
    public float asFloat() {
        return 0;
    }

    @Override
    public double asDouble() {
        return 0;
    }

    @Override
    public long asLong() {
        return 0;
    }

    @Override
    public short asShort() {
        return 0;
    }

    @Override
    public byte asByte() {
        return 0;
    }

    @Override
    public boolean asBoolean() {
        return false;
    }

    @NotNull
    @Override
    public String asString() {
        return "";
    }

    @Nullable
    @Override
    public Plugin getOwningPlugin() {
        return null;
    }

    @Override
    public void invalidate() {

    }
}
