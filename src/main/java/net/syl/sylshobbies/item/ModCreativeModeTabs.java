package net.syl.sylshobbies.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.syl.sylshobbies.SylsHobbies;
import net.syl.sylshobbies.block.ModBlocks;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SylsHobbies.MOD_ID);

    //adds items/blocks to the Syls Hobbies creative tab
    public static final RegistryObject<CreativeModeTab> TUTORIAL_TAB = CREATIVE_MODE_TABS.register("syls_hobbies_tab",
            ()-> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.FLUTE.get()))
                    .title(Component.translatable("creativetab.syls_hobbies_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.FLUTE.get());
                        pOutput.accept(ModItems.FLUTE_BODY.get());
                        pOutput.accept(ModItems.HEADJOINT.get());

                        pOutput.accept(ModItems.KEY_ASSEMBLY.get());
                        pOutput.accept(ModItems.PADS.get());
                        pOutput.accept(ModItems.KEY_CUPS.get());
                        pOutput.accept(ModItems.SPRINGS.get());
                        pOutput.accept(ModItems.ARMS.get());
                        pOutput.accept(ModItems.PINS.get());
                        pOutput.accept(ModItems.SHELLAC.get());
                        pOutput.accept(ModItems.KEYS.get());


                        pOutput.accept(ModBlocks.INSTRUMENT_WORKBENCH.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }

}
