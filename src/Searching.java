/** Linear and binary search written as generic methods (see lecture slides, chapter 9). */
public class Searching {

    /** Examines items one by one from min to max. Works on unsorted data. */
    public static <T extends Comparable<T>> boolean linearSearch(T[] data, int min, int max, T target) {
        int index = min;
        boolean found = false;

        while (!found && index <= max) {
            if (data[index].compareTo(target) == 0) {
                found = true;
            }
            index++;
        }
        return found;
    }

    /** Halves the search range on each step. The data MUST be sorted. */
    public static <T extends Comparable<T>> boolean binarySearch(T[] data, int min, int max, T target) {
        boolean found = false;
        int midpoint = (min + max) / 2;   // if two middle values, the first is used

        if (min > max) {
            return false;                 // base case: no candidates left
        }
        if (data[midpoint].compareTo(target) == 0) {
            found = true;
        } else if (data[midpoint].compareTo(target) > 0) {
            found = binarySearch(data, min, midpoint - 1, target);   // search lower half
        } else {
            found = binarySearch(data, midpoint + 1, max, target);   // search upper half
        }
        return found;
    }
}
