# Array Statistics and Search (Java)

A simple Java console program that calculates basic statistics for an integer array and searches for a user-provided value using linear and binary search.

## Features

- Reads an integer array from the user.
- Creates a sorted copy of the original array using bubble sort.
- Displays the minimum and maximum values.
- Calculates and displays the mean and median.
- Displays the mode, or `No mode` when no value is repeated.
- Searches for a value using:
  - **Linear search** on the original array.
  - **Binary search** on the sorted array.
- Displays the number of comparisons made by each search.

## Requirements

- Java Development Kit (JDK) installed.
- A terminal or command prompt.

## How to Run

1. Save the Java source code in a file named `ArrayStatistics.java`.
2. Open a terminal in the folder containing the file.
3. Compile the program:

   ```bash
   javac ArrayStatistics.java
   ```

4. Run the program:

   ```bash
   java ArrayStatistics
   ```

## Example

```text
Enter number of elements: 5
Enter the elements:
4 2 7 2 9
Minimum : 2
Maximum : 9
Mean    : 4.80
Median  : 4.00
Mode    : 2
Enter value to search: 7
Linear search: position 3 (original array), comparisons 3
Binary search: position 4 (sorted array), comparisons 2
```

*Note: Binary-search position refers to the sorted array, while linear-search position refers to the original array.*

## Methods Used

| Method | Purpose |
|---|---|
| `sortedCopy(int[] a)` | Returns a sorted copy of the array using bubble sort. |
| `mean(int[] a)` | Calculates the arithmetic mean. |
| `median(int[] s)` | Calculates the median of a sorted array. |
| `printMode(int[] s)` | Prints the most frequent value(s), or `No mode`. |
| `linearSearch(int[] a, int key)` | Searches the original array sequentially. |
| `binarySearch(int[] s, int key)` | Searches the sorted array using binary search. |

## Input Validation

The program checks that the number of elements is positive. If the entered size is zero or negative, it displays `Size must be positive` and exits.

## License

This project is provided for educational use.
