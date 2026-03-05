package github.clouboy13.haste_pot.init;

import github.clouboy13.haste_pot.HastePot;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class Iteminit {
    public static final Item HASTE_POT = register("haste_pot", new Item(new Item.Settings()));

    public static <T extends Item> T register(String name, T item){
        return  Registry.register(Registries.ITEM, HastePot.id(name), item);
    }

    public static void load(){
        System.out.println("Loading items: " + HASTE_POT);
    };
}
