package com.example.examplemod.core;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadingTest {
    @Test
    void yawTurnsClockwiseFromSouth() {
        assertEquals(Heading.SOUTH, Heading.fromYaw(0));
        assertEquals(Heading.WEST, Heading.fromYaw(90));
        assertEquals(Heading.NORTH, Heading.fromYaw(180));
        assertEquals(Heading.EAST, Heading.fromYaw(270));
    }

    @Test
    void yawOutsideOneTurnWrapsAround() {
        assertEquals(Heading.EAST, Heading.fromYaw(-90));
        assertEquals(Heading.SOUTH, Heading.fromYaw(-720));
        assertEquals(Heading.SOUTH, Heading.fromYaw(350));
    }

    @Test
    void eachHeadingCoversHalfAStepToEitherSide() {
        assertEquals(Heading.SOUTH, Heading.fromYaw(22));
        assertEquals(Heading.SOUTH_WEST, Heading.fromYaw(23));
        assertEquals(Heading.SOUTH_WEST, Heading.fromYaw(67));
        assertEquals(Heading.WEST, Heading.fromYaw(68));
    }
}
