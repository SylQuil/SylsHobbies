package net.syl.sylshobbies.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.syl.sylshobbies.SylsHobbies;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SylsHobbies.MOD_ID);

    //adds new item
    public static final RegistryObject<Item> FLUTE = ITEMS.register("flute",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> INSTRUMENT_KEY = ITEMS.register("instrument_key",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
