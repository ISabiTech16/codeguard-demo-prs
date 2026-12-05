package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PricingTest {

    @Test
    void totalMultipliesQuantityByUnitPrice() {
        assertEquals(300, Pricing.total(3, 100));
    }

    @Test
    void largeOrdersGetTenPercentOff() {
        assertEquals(1800, Pricing.discounted(20, 100));
    }
}
