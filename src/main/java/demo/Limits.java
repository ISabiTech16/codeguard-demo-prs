package demo;

public final class Limits {
    private Limits() {}

    public static boolean withinLimit(int used, int max) {
        return used <= max && max > 0;
    }

    public static int remaining(int used, int max) {
        return max - used;
    }
}