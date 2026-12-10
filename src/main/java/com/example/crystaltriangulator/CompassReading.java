package com.example.crystaltriangulator;

public class CompassReading {
    public final double x;
    public final double y;
    public final double z;
    public final float playerYaw;
    public double bearingYaw;
    public boolean bearingSet;
    public final long capturedAt;

    public CompassReading(double x, double y, double z, float playerYaw) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.playerYaw = playerYaw;
        this.bearingYaw = 0.0;
        this.bearingSet = false;
        this.capturedAt = System.currentTimeMillis();
    }

    public void setBearing(double yaw) {
        this.bearingYaw = normalizeYaw(yaw);
        this.bearingSet = true;
    }

    public static double normalizeYaw(double yaw) {
        yaw %= 360.0;
        if (yaw >= 180.0) yaw -= 360.0;
        if (yaw < -180.0) yaw += 360.0;
        return yaw;
    }
}
