/**
 * Sorting algorithms as generic methods. They only use compareTo, so when the
 * data is CountedLong every comparison is counted automatically.
 * O(n^2): selection, insertion, bubble.  O(n log n): quick, merge.
 */
public class Sorting {

    // ---------- O(n^2) ----------

    public static <T extends Comparable<T>> void selectionSort(T[] data) {
        for (int index = 0; index < data.length - 1; index++) {
            int min = index;
            for (int scan = index + 1; scan < data.length; scan++) {
                if (data[scan].compareTo(data[min]) < 0) {
                    min = scan;
                }
            }
            swap(data, min, index);
        }
    }

    public static <T extends Comparable<T>> void insertionSort(T[] data) {
        for (int index = 1; index < data.length; index++) {
            T key = data[index];
            int position = index;

            // shift larger values one step to the right
            while (position > 0 && data[position - 1].compareTo(key) > 0) {
                data[position] = data[position - 1];
                position--;
            }
            data[position] = key;
        }
    }

    public static <T extends Comparable<T>> void bubbleSort(T[] data) {
        for (int position = data.length - 1; position >= 0; position--) {
            for (int scan = 0; scan < position; scan++) {
                if (data[scan].compareTo(data[scan + 1]) > 0) {
                    swap(data, scan, scan + 1);
                }
            }
        }
    }

    // ---------- O(n log n) ----------

    public static <T extends Comparable<T>> void quickSort(T[] data) {
        quickSort(data, 0, data.length - 1);
    }

    private static <T extends Comparable<T>> void quickSort(T[] data, int min, int max) {
        if (min < max) {
            int indexOfPartition = partition(data, min, max);
            quickSort(data, min, indexOfPartition - 1);
            quickSort(data, indexOfPartition + 1, max);
        }
    }

    private static <T extends Comparable<T>> int partition(T[] data, int min, int max) {
        // The middle element is the partition element (avoids the worst case on sorted data)
        swap(data, min, (min + max) / 2);
        T partitionElement = data[min];
        int left = min;
        int right = max;

        while (left < right) {
            while (left < right && data[left].compareTo(partitionElement) <= 0) {
                left++;
            }
            while (data[right].compareTo(partitionElement) > 0) {
                right--;
            }
            if (left < right) {
                swap(data, left, right);
            }
        }
        swap(data, min, right);   // partition element to its final place
        return right;
    }

    public static <T extends Comparable<T>> void mergeSort(T[] data) {
        mergeSort(data, 0, data.length - 1);
    }

    private static <T extends Comparable<T>> void mergeSort(T[] data, int min, int max) {
        if (min < max) {
            int mid = (min + max) / 2;
            mergeSort(data, min, mid);
            mergeSort(data, mid + 1, max);
            merge(data, min, mid, max);
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static <T extends Comparable<T>> void merge(T[] data, int first, int mid, int last) {
        T[] temp = (T[]) new Comparable[last - first + 1];
        int first1 = first, last1 = mid;
        int first2 = mid + 1, last2 = last;
        int index = 0;

        while (first1 <= last1 && first2 <= last2) {
            if (data[first1].compareTo(data[first2]) < 0) {
                temp[index++] = data[first1++];
            } else {
                temp[index++] = data[first2++];
            }
        }
        while (first1 <= last1) {
            temp[index++] = data[first1++];
        }
        while (first2 <= last2) {
            temp[index++] = data[first2++];
        }
        for (index = 0; index < temp.length; index++) {
            data[first + index] = temp[index];
        }
    }

    // ---------- helpers ----------

    private static <T extends Comparable<T>> void swap(T[] data, int index1, int index2) {
        T temp = data[index1];
        data[index1] = data[index2];
        data[index2] = temp;
    }

    /** Extra: checks that the array really is in ascending order. */
    public static <T extends Comparable<T>> boolean isSorted(T[] data) {
        for (int i = 1; i < data.length; i++) {
            if (data[i - 1].compareTo(data[i]) > 0) {
                return false;
            }
        }
        return true;
    }
}
