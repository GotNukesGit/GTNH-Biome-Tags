package com.samelon.biometagshud;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

@Mod(
    modid = BiomeTagsHUD.MODID,
    version = Tags.VERSION,
    name = BiomeTagsHUD.NAME,
    acceptedMinecraftVersions = "[1.7.10]",
    acceptableRemoteVersions = "*",
    guiFactory = "com.samelon.biometagshud.client.GuiFactory")
public class BiomeTagsHUD {

    public static final String MODID = "biometagshud";
    public static final String NAME = "Biome Tags HUD";
    public static final Logger LOG = LogManager.getLogger(MODID);

    @SidedProxy(
        clientSide = "com.samelon.biometagshud.ClientProxy",
        serverSide = "com.samelon.biometagshud.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }
}
