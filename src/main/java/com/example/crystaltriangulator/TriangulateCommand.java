package com.example.crystaltriangulator;

import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;

import java.util.Locale;

public class TriangulateCommand extends CommandBase {
    @Override
    public String getCommandName() {
        return "triangulate";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/triangulate <reset|show|bearing <minecraft-yaw>|solve|hud>";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) throws CommandException {
        if (args.length == 0) {
            chat("Use /triangulate reset, show, bearing <yaw>, solve, or hud.");
            return;
        }

        String sub = args[0].toLowerCase(Locale.ROOT);
        if ("reset".equals(sub)) {
            ModState.reset();
            chat(ModState.status);
        } else if ("show".equals(sub)) {
            showReadings();
        } else if ("bearing".equals(sub)) {
            if (args.length < 2) {
                chat("Usage: /triangulate bearing <minecraft-yaw>");
                return;
            }
            CompassReading latest = ModState.latest();
            if (latest == null) {
                chat("No reading saved yet. Use the Wishing Compass first.");
                return;
            }
            try {
                latest.setBearing(Double.parseDouble(args[1]));
                ModState.result = null;
                chat("Bearing saved for latest reading: " +
                     String.format(Locale.US, "%.2f", latest.bearingYaw) +
                     " degrees (Minecraft yaw convention).");
            } catch (NumberFormatException ex) {
                chat("That bearing is not a number.");
            }
        } else if ("solve".equals(sub)) {
            if (ModState.first == null || ModState.second == null) {
                chat("You need two compass readings first.");
                return;
            }
            Triangulation.Result r = Triangulation.intersect(ModState.first, ModState.second);
            if (r == null) {
                chat("Cannot solve: set both bearings and make sure the rays intersect in front of both readings.");
                return;
            }
            ModState.result = r;
            ModState.status = "Intersection calculated. Check the waypoint below.";
            chat(String.format(Locale.US, "Estimated waypoint: X %.2f, Z %.2f", r.x, r.z));
        } else if ("hud".equals(sub)) {
            ModState.hudEnabled = !ModState.hudEnabled;
            chat("HUD " + (ModState.hudEnabled ? "enabled." : "disabled."));
        } else {
            chat(getCommandUsage(sender));
        }
    }

    private void showReadings() {
        if (ModState.first == null) chat("Reading 1: none");
        else chat(format("Reading 1", ModState.first));
        if (ModState.second == null) chat("Reading 2: none");
        else chat(format("Reading 2", ModState.second));
        if (ModState.result != null) {
            chat(String.format(Locale.US, "Waypoint X %.2f Z %.2f", ModState.result.x, ModState.result.z));
        }
    }

    private String format(String label, CompassReading r) {
        return String.format(Locale.US, "%s: X %.1f Y %.1f Z %.1f | camera yaw %.1f | bearing %s",
            label, r.x, r.y, r.z, r.playerYaw,
            r.bearingSet ? String.format(Locale.US, "%.1f", r.bearingYaw) : "unset");
    }

    private void chat(String message) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer != null) mc.thePlayer.addChatMessage(new ChatComponentText("[Triangulator] " + message));
    }
}
