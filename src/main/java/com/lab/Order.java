package com.lab;

import java.util.Objects;

public record Order(String id, String customer, double unitPrice, int quantity) {

    /** Two orders are the same order when they have the same id, whatever else changed since. */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order other)) return false;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
