package demo;

public final class Pricing {
    private Pricing() {}

    public static int total(int qty, int unitPrice) {
        return qty * unitPrice;
    }

    /** Orders of 10 or more units get 10% off. */
    public static int discounted(int qty, int unitPrice) {
        int total = qty * unitPrice;
        if (qty >= 10) {
            total = total - total / 10;
        }
        return total;
    }
}
