package com.example.crystaltriangulator;

import net.minecraft.client.Minecraft;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = CrystalHollowsTriangulator.MODID,
     name = CrystalHollowsTriangulator.NAME,
     version = CrystalHollowsTriangulator.VERSION,
     acceptedMinecraftVersions = "[1.8.9]")
public class CrystalHollowsTriangulator {
    public static final String MODID = "crystalhollowstriangulator";
    public static final String NAME = "Crystal Hollows Compass Triangulator";
    public static final String VERSION = "1.0.0";

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        if (Minecraft.getMinecraft().thePlayer != null) {
            // Client-only mod. Commands and events are registered below.
        }
        MinecraftForge.EVENT_BUS.register(new ClientEvents());
        ClientCommandHandler.instance.registerCommand(new TriangulateCommand());
    }
}
