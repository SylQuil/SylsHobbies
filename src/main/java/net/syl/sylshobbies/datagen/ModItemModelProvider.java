package net.syl.sylshobbies.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.syl.sylshobbies.SylsHobbies;
import net.syl.sylshobbies.item.ModItems;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, SylsHobbies.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        simpleItem(ModItems.FLUTE)
        simpleItem(ModItems.FLUTE_BODY)
        simpleItem(ModItems.HEADJOINT)
        simpleItem(ModItems.ARMS)
        simpleItem(ModItems.KEY_ASSEMBLY)
        simpleItem(ModItems.KEY_CUPS)
        simpleItem(ModItems.KEYS)
        simpleItem(ModItems.SHELLAC)
        simpleItem(ModItems.SPRINGS)
        simpleItem(ModItems.PINS)
        simpleItem(ModItems.PADS)
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(SylsHobbies.MOD_ID, "item/" + item.getId().getPath()));

    }
}
