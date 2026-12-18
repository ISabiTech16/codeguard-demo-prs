package com.lab;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void equalsIsReflexive() {
        Order a = new Order("A1", "ann@example.com", 10.0, 2);
        assertEquals(a, a);
    }

    @Test
    void ordersWithTheSameIdAreEqualAndShareAHashCode() {
        Order first = new Order("A1", "ann@example.com", 10.0, 2);
        Order updated = new Order("A1", "ann@example.com", 12.5, 3);
        assertEquals(first, updated);
        assertEquals(first.hashCode(), updated.hashCode());
    }

    @Test
    void ordersWithDifferentIdsAreNotEqual() {
        assertNotEquals(new Order("A1", "x", 1.0, 1), new Order("A2", "x", 1.0, 1));
    }

    @Test
    void aSetKeepsOneOrderPerId() {
        Set<Order> set = new HashSet<>();
        set.add(new Order("A1", "x", 1.0, 1));
        set.add(new Order("A1", "x", 2.0, 5));
        assertEquals(1, set.size());
    }

    @Test
    void anOrderIsNeverEqualToSomethingThatIsNotAnOrder() {
        Order a = new Order("A1", "x", 1.0, 1);
        assertNotEquals(a, "A1");
        assertNotEquals(a, null);
        assertFalse(a.equals(new Object()));
    }
}
