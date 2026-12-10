package net.syl.sylshobbies.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.syl.sylshobbies.SylsHobbies;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SylsHobbies.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TUTORIAL_TAB = CREATIVE_MODE_TABS.register("syls_hobbies_tab",
            ()-> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.FLUTE.get()))
                    .title(Component.translatable("creativetab.syls_hobbies_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.FLUTE.get());
                        pOutput.accept(ModItems.INSTRUMENT_KEY.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }

}
