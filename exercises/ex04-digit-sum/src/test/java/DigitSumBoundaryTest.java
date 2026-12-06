import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Regression tests for digit sums at the limits of the int range. */
class DigitSumBoundaryTest {

    @Test
    void minimumIntegerIgnoresSignWithoutOverflow() {
        assertEquals(47, DigitSum.digitSum(Integer.MIN_VALUE));
    }

    @Test
    void maximumIntegerSumsAllDigits() {
        assertEquals(46, DigitSum.digitSum(Integer.MAX_VALUE));
    }
}
