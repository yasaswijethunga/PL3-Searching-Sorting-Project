import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.function.Consumer;

/** Measures comparisons and elapsed milliseconds of five sorting algorithms for sizes n, 2n, ..., 10n. */
public class Performance {

    /** The n of the task: the data set sizes are BASE_SIZE, 2*BASE_SIZE, ..., 10*BASE_SIZE. */
    public static final int BASE_SIZE = 2000;
    public static final int STEPS = 10;

    public enum Order { RANDOM, SORTED, REVERSED }

    private static final Random random = new Random();

    /** Algorithms in alphabetical order (same as the example output). */
    private static Map<String, Consumer<CountedLong[]>> algorithms() {
        Map<String, Consumer<CountedLong[]>> map = new LinkedHashMap<>();
        map.put("bubbleSort", Sorting::bubbleSort);
        map.put("insertionSort", Sorting::insertionSort);
        map.put("mergeSort", Sorting::mergeSort);
        map.put("quickSort", Sorting::quickSort);
        map.put("selectionSort", Sorting::selectionSort);
        return map;
    }

    /** Menu choice 5: random data, prints the table and saves it also as CSV for Excel. */
    public static void runAndPrint() {
        Map<String, long[][]> results = measure(Order.RANDOM);
        printTable(results, Order.RANDOM);
        try {
            writeCsv("performance_results.csv", results, Order.RANDOM, false);
            System.out.println();
            System.out.println("Results saved to performance_results.csv");
        } catch (IOException e) {
            System.out.println("Could not save CSV: " + e.getMessage());
        }
    }

    /** Extra: measures all three data orders and writes them to one CSV (run: java Main --export). */
    public static void exportAllOrders(String fileName) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(fileName))) {
            out.println("algorithm,order,measure," + sizesAsCsv());
            for (Order order : Order.values()) {
                writeRows(out, measure(order), order);
            }
        }
    }

    // ---------- measuring ----------

    /** result[0] = comparisons per size, result[1] = milliseconds per size. */
    private static Map<String, long[][]> measure(Order order) {
        warmUp();
        Map<String, long[][]> results = new LinkedHashMap<>();

        for (Map.Entry<String, Consumer<CountedLong[]>> algo : algorithms().entrySet()) {
            long[][] r = new long[2][STEPS];
            for (int step = 1; step <= STEPS; step++) {
                CountedLong[] data = createData(step * BASE_SIZE, order);

                CountedLong.resetComparisonCount();
                long start = System.nanoTime();
                algo.getValue().accept(data);
                long elapsedMs = (System.nanoTime() - start) / 1_000_000;
                long comparisons = CountedLong.getComparisonCount();   // read before the check below adds more

                if (!Sorting.isSorted(data)) {
                    throw new IllegalStateException(algo.getKey() + " did not sort correctly!");
                }
                r[0][step - 1] = comparisons;
                r[1][step - 1] = elapsedMs;
            }
            results.put(algo.getKey(), r);
        }
        return results;
    }

    /** Extra: a small throw-away run so that Java's JIT compiler has warmed up before measuring. */
    private static void warmUp() {
        for (Consumer<CountedLong[]> algo : algorithms().values()) {
            algo.accept(createData(1000, Order.RANDOM));
        }
    }

    private static CountedLong[] createData(int size, Order order) {
        CountedLong[] data = new CountedLong[size];
        for (int i = 0; i < size; i++) {
            data[i] = new CountedLong(random.nextInt(1_000_000));
        }
        if (order != Order.RANDOM) {
            Sorting.quickSort(data);
            if (order == Order.REVERSED) {
                for (int i = 0; i < size / 2; i++) {
                    CountedLong tmp = data[i];
                    data[i] = data[size - 1 - i];
                    data[size - 1 - i] = tmp;
                }
            }
        }
        return data;
    }

    // ---------- output ----------

    private static void printTable(Map<String, long[][]> results, Order order) {
        System.out.printf("%-34s", "");
        for (int step = 1; step <= STEPS; step++) {
            System.out.printf("%-12d", step * BASE_SIZE);
        }
        System.out.println();

        String orderName = order.name().toLowerCase();
        for (Map.Entry<String, long[][]> e : results.entrySet()) {
            printRow(e.getKey() + "," + orderName + ",comparisons", e.getValue()[0]);
            printRow(e.getKey() + "," + orderName + ",ms", e.getValue()[1]);
        }
    }

    private static void printRow(String label, long[] values) {
        System.out.printf("%-34s", label);
        for (long v : values) {
            System.out.printf("%-12d", v);
        }
        System.out.println();
    }

    private static String sizesAsCsv() {
        StringBuilder sb = new StringBuilder();
        for (int step = 1; step <= STEPS; step++) {
            sb.append(step * BASE_SIZE).append(step < STEPS ? "," : "");
        }
        return sb.toString();
    }

    private static void writeCsv(String fileName, Map<String, long[][]> results, Order order, boolean append)
            throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(fileName, append))) {
            out.println("algorithm,order,measure," + sizesAsCsv());
            writeRows(out, results, order);
        }
    }

    private static void writeRows(PrintWriter out, Map<String, long[][]> results, Order order) {
        for (Map.Entry<String, long[][]> e : results.entrySet()) {
            out.println(e.getKey() + "," + order.name().toLowerCase() + ",comparisons," + join(e.getValue()[0]));
            out.println(e.getKey() + "," + order.name().toLowerCase() + ",ms," + join(e.getValue()[1]));
        }
    }

    private static String join(long[] values) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            sb.append(values[i]).append(i < values.length - 1 ? "," : "");
        }
        return sb.toString();
    }
}
