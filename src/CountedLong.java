/**
 * Wraps one long value and counts every comparison made between two
 * CountedLong objects. The counter is static, so it is shared by all objects
 * and tells how many comparisons a sorting algorithm made in total.
 */
public class CountedLong implements Comparable<CountedLong> {

    // One counter shared by all objects
    private static long comparisonCount = 0;

    private final long value;

    public CountedLong(long value) {
        this.value = value;
    }

    public long getValue() {
        return value;
    }

    @Override
    public int compareTo(CountedLong other) {
        comparisonCount++;
        return Long.compare(this.value, other.value);
    }

    public static long getComparisonCount() {
        return comparisonCount;
    }

    public static void resetComparisonCount() {
        comparisonCount = 0;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
