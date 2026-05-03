package com.example.industrialmod;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafxmod.FXModLanguageProvider;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.javafxmod.FXModLanguageProvider;

import com.example.industrialmod.block.ModBlocks;
import com.example.industrialmod.item.ModItems;
import com.example.industrialmod.creativetab.ModCreativeTabs;

@Mod(IndustrialMod.MOD_ID)
public class IndustrialMod {
    public static final String MOD_ID = "industrialmod";

    public IndustrialMod(FMLModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModCreativeTabs.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @net.minecraftforge.api.distmarker.OnlyIn(Dist.CLIENT)
        public static void onClientSetup(FMLClientSetupEvent event) {
        }
    }
}
