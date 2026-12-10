package com.example.crystaltriangulator;

import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.Locale;

public class ClientEvents {
    private long lastCaptureMs = 0L;

    @SubscribeEvent
    public void onPlayerInteract(PlayerInteractEvent event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (!event.world.isRemote || mc.thePlayer == null || event.entityPlayer != mc.thePlayer) return;

        if (event.action != PlayerInteractEvent.Action.RIGHT_CLICK_AIR &&
            event.action != PlayerInteractEvent.Action.RIGHT_CLICK_BLOCK) return;

        ItemStack held = mc.thePlayer.getHeldItem();
        if (held == null) return;

        String displayName = held.getDisplayName().toLowerCase(Locale.ROOT);
        if (!displayName.contains("wishing compass") &&
            !displayName.contains("nearest location compass")) return;

        long now = System.currentTimeMillis();
        if (now - lastCaptureMs < 900L) return;
        lastCaptureMs = now;

        CompassReading reading = new CompassReading(
            mc.thePlayer.posX,
            mc.thePlayer.posY,
            mc.thePlayer.posZ,
            mc.thePlayer.rotationYaw
        );
        ModState.addReading(reading);

        mc.thePlayer.addChatMessage(new ChatComponentText(
            "[Triangulator] Saved reading at X " + Math.round(reading.x) +
            ", Y " + Math.round(reading.y) + ", Z " + Math.round(reading.z) +
            " | camera yaw " + String.format(Locale.US, "%.1f", reading.playerYaw) +
            ". Compass bearing still needs calibration."
        ));
    }

    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Post event) {
        if (event.type != RenderGameOverlayEvent.ElementType.ALL || !ModState.hudEnabled) return;

        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null) return;

        int x = 8;
        int y = 8;
        mc.fontRendererObj.drawStringWithShadow("Crystal Hollows Triangulator v1.0", x, y, 0x55FFFF);
        y += 12;
        mc.fontRendererObj.drawStringWithShadow(ModState.status, x, y, 0xFFFFFF);
        y += 12;

        if (ModState.first != null) {
            CompassReading r = ModState.first;
            mc.fontRendererObj.drawStringWithShadow(
                "1: " + Math.round(r.x) + ", " + Math.round(r.y) + ", " + Math.round(r.z) +
                " | yaw " + String.format(Locale.US, "%.1f", r.playerYaw) +
                (r.bearingSet ? " | bearing " + String.format(Locale.US, "%.1f", r.bearingYaw) : " | bearing ?"),
                x, y, 0xAAFFAA);
            y += 12;
        }

        if (ModState.second != null) {
            CompassReading r = ModState.second;
            mc.fontRendererObj.drawStringWithShadow(
                "2: " + Math.round(r.x) + ", " + Math.round(r.y) + ", " + Math.round(r.z) +
                " | yaw " + String.format(Locale.US, "%.1f", r.playerYaw) +
                (r.bearingSet ? " | bearing " + String.format(Locale.US, "%.1f", r.bearingYaw) : " | bearing ?"),
                x, y, 0xAAFFAA);
            y += 12;
        }

        if (ModState.result != null) {
            double dx = ModState.result.x - mc.thePlayer.posX;
            double dz = ModState.result.z - mc.thePlayer.posZ;
            double distance = Math.sqrt(dx * dx + dz * dz);
            mc.fontRendererObj.drawStringWithShadow(
                String.format(Locale.US, "Waypoint: X %.1f Z %.1f | %.1f blocks", ModState.result.x, ModState.result.z, distance),
                x, y, 0xFFFF55);
        }
    }
}
