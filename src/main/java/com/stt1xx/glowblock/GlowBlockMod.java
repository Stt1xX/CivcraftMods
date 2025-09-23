package com.stt1xx.glowblock;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod("glow_block")
public class GlowBlockMod{

    private static final Logger LOGGER = LogManager.getLogger();
    private static final Block GLOWING_BLOCK = new GlowingBlock().setRegistryName("glow_block", "glowing_block");


    public GlowBlockMod() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::doClientStuff);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void setup(final FMLCommonSetupEvent event) {
        LOGGER.info("Glow Block mod setup complete!");
    }

    private void doClientStuff(final FMLClientSetupEvent event) {
        LOGGER.info("Glow Block client setup complete!");
    }

    @Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class RegistryEvents {
        
        @SubscribeEvent
        public static void onBlocksRegistry(final RegistryEvent.Register<Block> blockRegistryEvent) {
            blockRegistryEvent.getRegistry().register(GLOWING_BLOCK);
            LOGGER.info("Glowing block registered!");
        }

        @SubscribeEvent
        public static void onItemsRegistry(final RegistryEvent.Register<Item> itemRegistryEvent) {
            Item.Properties itemProperties = new Item.Properties().group(ItemGroup.BUILDING_BLOCKS);
            BlockItem blockItem = new BlockItem(GLOWING_BLOCK, itemProperties);
            blockItem.setRegistryName(GLOWING_BLOCK.getRegistryName());
            
            itemRegistryEvent.getRegistry().register(blockItem);
            LOGGER.info("Glowing Block item registered!");
        }
    }

}