import java.io.IOException;
import java.util.Random;
import java.util.Scanner;
import java.util.function.Consumer;

/** Menu based testbed for searching and sorting algorithms (PL3 project, 5 points). */
public class Main {

    private static final int LIST_SIZE = 10;
    private static final Random random = new Random();

    public static void main(String[] args) throws IOException {
        // Extra: "java Main --export" writes measurements of all data orders to a CSV and exits
        if (args.length > 0 && args[0].equals("--export")) {
            Performance.exportAllOrders("performance_all_orders.csv");
            System.out.println("Saved performance_all_orders.csv");
            return;
        }

        Scanner in = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String choice = in.nextLine().trim();

            switch (choice) {
                case "1":
                    runSearch(in, "linear");
                    break;
                case "2":
                    runSearch(in, "binary");
                    break;
                case "3":
                    runSort("insertion sorting", Sorting::insertionSort);
                    break;
                case "4":
                    runSort("quicksort", Sorting::quickSort);
                    break;
                case "5":
                    Performance.runAndPrint();
                    break;
                case "q":
                case "Q":
                    running = false;
                    break;
                default:
                    System.out.println("Unknown choice: '" + choice + "'.");
            }
        }
        in.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Menu of Searching and Sorting Testbed.");
        System.out.println();
        System.out.println("1)   Linear searching");
        System.out.println("2)   Binary searching");
        System.out.println("3)   n^2 type of sorting");
        System.out.println("4)   n * log(n) type of sorting");
        System.out.println("5)   Sorting performance");
        System.out.println();
        System.out.println("q/Q) Quit");
        System.out.println();
        System.out.print("Your choice:  ");
    }

    /** Choices 1 and 2: search a value in the list 0, ..., 9 with the given algorithm. */
    private static void runSearch(Scanner in, String type) {
        // A new list is created on each run, so runs cannot disturb each other
        Integer[] data = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        System.out.print("In the list are values 0, ..., 9; which value would you like to search with "
                + type + " search? ");
        int target;
        try {
            target = Integer.parseInt(in.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println();
            System.out.println("Not a number.");
            return;
        }

        boolean found = type.equals("linear")
                ? Searching.linearSearch(data, 0, data.length - 1, target)
                : Searching.binarySearch(data, 0, data.length - 1, target);

        System.out.println();
        System.out.println(found ? "Found" : "Not found");
    }

    /** Choices 3 and 4: sort ten random integers and show them before and after. */
    private static void runSort(String name, Consumer<Integer[]> sorter) {
        Integer[] data = new Integer[LIST_SIZE];
        for (int i = 0; i < data.length; i++) {
            data[i] = random.nextInt(201) - 100;   // range -100 ... 100
        }

        System.out.println();
        System.out.println("Data set before " + name + ":");
        printArray(data);

        sorter.accept(data);

        System.out.println();
        System.out.println("Data set after " + name + ":");
        printArray(data);
    }

    private static void printArray(Integer[] data) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < data.length; i++) {
            sb.append(data[i]).append(i < data.length - 1 ? " " : "");
        }
        System.out.println(sb);
    }
}
