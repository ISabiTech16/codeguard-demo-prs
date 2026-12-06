package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitsTest {

    @Test
    void underTheLimitIsAllowed() {
        assertTrue(Limits.withinLimit(5, 10));
    }

    @Test
    void overTheLimitIsRejected() {
        assertFalse(Limits.withinLimit(11, 10));
    }

    @Test
    void remainingIsMaxMinusUsed() {
        assertEquals(7, Limits.remaining(3, 10));
    }
}