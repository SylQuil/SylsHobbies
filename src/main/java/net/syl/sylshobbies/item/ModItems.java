package net.syl.sylshobbies.item;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.syl.sylshobbies.SylsHobbies;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SylsHobbies.MOD_ID);

    //Flute specific Items
    public static final RegistryObject<Item> FLUTE = ITEMS.register("flute",
            () -> new Item(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> FLUTE_BODY = ITEMS.register("flute_body",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> HEADJOINT = ITEMS.register("headjoint",
            () -> new Item(new Item.Properties()));

    //Shared Instrument Items
    public static final RegistryObject<Item> KEY_ASSEMBLY = ITEMS.register("key_assembly",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> PADS = ITEMS.register("pads",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> KEY_CUPS = ITEMS.register("key_cups",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SPRINGS = ITEMS.register("springs",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ARMS = ITEMS.register("arms",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> PINS = ITEMS.register("pins",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SHELLAC = ITEMS.register("shellac",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> KEYS = ITEMS.register("keys",
            () -> new Item(new Item.Properties()));

    //Armor materials
    public static final RegistryObject<Item> BARDIC_LEATHERS = ITEMS.register("bardic_leathers",
            () -> new Item(new Item.Properties()));

    //Armor
    public static final RegistryObject<Item> BARDIC_HELMET = ITEMS.register("bardic_helmet",
            () -> new ArmorItem(ModArmorMaterials.BARDIC_LEATHERS, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> BARDIC_CHESTPLATE = ITEMS.register("bardic_chestplate",
            () -> new ArmorItem(ModArmorMaterials.BARDIC_LEATHERS, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> BARDIC_LEGGINGS = ITEMS.register("bardic_leggings",
            () -> new ArmorItem(ModArmorMaterials.BARDIC_LEATHERS, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> BARDIC_BOOTS = ITEMS.register("bardic_boots",
            () -> new ArmorItem(ModArmorMaterials.BARDIC_LEATHERS, ArmorItem.Type.BOOTS, new Item.Properties()));




    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }



}
