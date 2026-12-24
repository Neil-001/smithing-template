package com.example.examplemod.core;

import java.util.Locale;

public enum Heading {
    SOUTH,
    SOUTH_WEST,
    WEST,
    NORTH_WEST,
    NORTH,
    NORTH_EAST,
    EAST,
    SOUTH_EAST;

    public static Heading fromYaw(float yaw) {
        return values()[Math.floorMod(Math.round(yaw / 45), values().length)];
    }

    public String key() {
        return "heading.examplemod." + name().toLowerCase(Locale.ROOT);
    }
}
