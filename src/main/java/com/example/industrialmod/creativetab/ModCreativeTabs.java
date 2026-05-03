package com.example.industrialmod.creativetab;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import com.example.industrialmod.IndustrialMod;
import com.example.industrialmod.block.ModBlocks;
import com.example.industrialmod.item.ModItems;
import net.minecraft.world.item.CreativeModeTab.TabVisibility;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(ForgeRegistries.CREATIVE_MODE_TABS, IndustrialMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> INDUSTRIAL_TAB = CREATIVE_MODE_TABS.register("industrial_tab",
            () -> CreativeModeTab.builder()
                    .title(net.minecraft.network.chat.Component.literal("Industrial Mod"))
                    .withTabsBefore(CreativeModeTab.TAB_BUILDING_BLOCKS.getId())
                    .icon(() -> ModItems.COPPER_INGOT.get().getDefaultInstance())
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.COPPER_INGOT.get());
                        pOutput.accept(ModItems.STEEL_INGOT.get());
                        pOutput.accept(ModItems.CIRCUIT.get());
                        pOutput.accept(ModBlocks.COPPER_ORE.get());
                        pOutput.accept(ModBlocks.COPPER_BLOCK.get());
                        pOutput.accept(ModBlocks.FURNACE.get());
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
