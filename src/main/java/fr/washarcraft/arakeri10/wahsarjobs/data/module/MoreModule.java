package fr.washarcraft.arakeri10.wahsarjobs.data.module;

import app.ashcon.intake.parametric.AbstractModule;
import org.bukkit.inventory.ItemStack;

public class MoreModule extends AbstractModule {

    @Override
    protected void configure(){
        bind(ItemStack.class).annotatedWith(Hand.class).toProvider(new HandedItemProvider());
    }
}
