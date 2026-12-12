# PL3 Searching and Sorting Project

Java console program for the Programming Languages 3 course project. All five steps are implemented:

1. Linear searching
2. Binary searching
3. O(n^2) sorting (insertion sort)
4. O(n log n) sorting (quicksort)
5. Sorting performance (comparisons and milliseconds for five algorithms, data sizes n ... 10n)

## Files

- `src/Main.java` - menu and user interface
- `src/Searching.java` - linear and binary search
- `src/Sorting.java` - selection, insertion, bubble, quick and merge sort
- `src/CountedLong.java` - long value with a shared comparison counter
- `src/Performance.java` - performance measurements and CSV export
- `PerformanceResults.xlsx` - Excel diagrams made from the measurements
- `performance_*.csv` - measurement results

## Run in IntelliJ

1. File -> Open and select this folder.
2. Set a JDK (Java 11 or newer) in File -> Project Structure if asked.
3. Mark `src` as Sources Root if needed.
4. Open `src/Main.java`, right-click -> Run 'Main.main()'.

## Run from the command line

```
javac -d out src/*.java
java -cp out Main
java -cp out Main --export
```

`--export` writes `performance_all_orders.csv` (random, sorted and reversed data).
