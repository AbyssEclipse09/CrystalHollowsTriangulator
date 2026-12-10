package com.example.crystaltriangulator;

public final class ModState {
    public static CompassReading first;
    public static CompassReading second;
    public static Triangulation.Result result;
    public static boolean hudEnabled = true;
    public static String status = "Hold a Wishing Compass and right-click to record.";

    private ModState() {}

    public static void addReading(CompassReading reading) {
        if (first == null || (first != null && second != null)) {
            first = reading;
            second = null;
            result = null;
            status = "Reading 1 saved. Move sideways, then use the compass again.";
        } else {
            second = reading;
            result = null;
            status = "Reading 2 saved. Set both bearings with /triangulate bearing <yaw>.";
        }
    }

    public static CompassReading latest() {
        if (second != null) return second;
        return first;
    }

    public static void reset() {
        first = null;
        second = null;
        result = null;
        status = "Reset. Ready for reading 1.";
    }
}

