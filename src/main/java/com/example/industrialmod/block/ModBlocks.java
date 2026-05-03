package com.example.industrialmod.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import com.example.industrialmod.IndustrialMod;
import com.example.industrialmod.item.ModItems;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, IndustrialMod.MOD_ID);

    public static final RegistryObject<Block> COPPER_ORE = BLOCKS.register("copper_ore",
            () -> new Block(BlockBehaviour.Properties.of(Material.STONE)
                    .strength(3.0f, 3.0f)
                    .requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> COPPER_BLOCK = BLOCKS.register("copper_block",
            () -> new Block(BlockBehaviour.Properties.of(Material.METAL)
                    .strength(5.0f, 6.0f)
                    .requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> FURNACE = BLOCKS.register("industrial_furnace",
            () -> new Block(BlockBehaviour.Properties.of(Material.METAL)
                    .strength(5.0f, 6.0f)
                    .requiresCorrectToolForDrops()));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
