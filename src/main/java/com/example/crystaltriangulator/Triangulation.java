package com.example.crystaltriangulator;

public final class Triangulation {
    private Triangulation() {}

    public static class Result {
        public final double x;
        public final double z;
        public final double firstDistance;
        public final double secondDistance;

        Result(double x, double z, double firstDistance, double secondDistance) {
            this.x = x;
            this.z = z;
            this.firstDistance = firstDistance;
            this.secondDistance = secondDistance;
        }
    }

    // Bearing convention matches Minecraft yaw:
    // 0 = +Z, +90 = -X, -90 = +X, +/-180 = -Z.
    public static Result intersect(CompassReading a, CompassReading b) {
        if (a == null || b == null || !a.bearingSet || !b.bearingSet) return null;

        double aRad = Math.toRadians(a.bearingYaw);
        double bRad = Math.toRadians(b.bearingYaw);

        double ax = -Math.sin(aRad);
        double az =  Math.cos(aRad);
        double bx = -Math.sin(bRad);
        double bz =  Math.cos(bRad);

        double dx = b.x - a.x;
        double dz = b.z - a.z;
        double cross = ax * bz - az * bx;

        if (Math.abs(cross) < 0.0001) return null;

        double t = (dx * bz - dz * bx) / cross;
        double u = (dx * az - dz * ax) / cross;

        // Only accept an intersection in front of both compass readings.
        if (t <= 0.0 || u <= 0.0) return null;

        return new Result(a.x + t * ax, a.z + t * az, t, u);
    }
}
