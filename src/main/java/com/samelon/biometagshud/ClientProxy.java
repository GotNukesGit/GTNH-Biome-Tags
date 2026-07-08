package com.samelon.biometagshud;

import net.minecraftforge.common.MinecraftForge;

import com.samelon.biometagshud.client.BiomeTagsOverlay;
import com.samelon.biometagshud.client.KeyHandler;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;

public class ClientProxy extends CommonProxy {

    @Override
    public void init(FMLInitializationEvent event) {
        super.init(event);
        MinecraftForge.EVENT_BUS.register(new BiomeTagsOverlay());
        FMLCommonHandler.instance()
            .bus()
            .register(new KeyHandler());
    }
}
