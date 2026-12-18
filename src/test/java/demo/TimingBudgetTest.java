package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.ThreadLocalRandom;
import org.junit.jupiter.api.Test;

class TimingBudgetTest {

    @Test
    void arithmeticStillWorks() {
        assertEquals(300, 3 * 100);
    }

    @Test
    void completesInsideTheTimeBudget() {
        // stands in for a timing-dependent assertion: passes on some runs and fails on others
        int simulatedDelayBucket = ThreadLocalRandom.current().nextInt(2);
        assertEquals(0, simulatedDelayBucket, "took longer than the budget on this run");
    }
}
