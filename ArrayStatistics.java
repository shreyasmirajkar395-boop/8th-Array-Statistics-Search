import java.util.Scanner;

public class ArrayStatistics {

    static int[] sortedCopy(int[] a) {
        int[] s = a.clone();
        for (int i = 0; i < s.length - 1; i++) {
            for (int j = 0; j < s.length - 1 - i; j++) {
                if (s[j] > s[j + 1]) {
                    int t = s[j];
                    s[j] = s[j + 1];
                    s[j + 1] = t;
                }
            }
        }
        return s;
    }

    static double mean(int[] a) {
        long sum = 0;
        for (int x : a) sum += x;
        return (double) sum / a.length;
    }

    static double median(int[] s) {
        int n = s.length;
        if (n % 2 == 1) return s[n / 2];
        return ((double) s[n / 2 - 1] + s[n / 2]) / 2;
    }

    static void printMode(int[] s) {
        int best = 1, count = 1;
        for (int i = 1; i < s.length; i++) {
            count = (s[i] == s[i - 1]) ? count + 1 : 1;
            if (count > best) best = count;
        }
        System.out.print("Mode    : ");
        if (best == 1) {
            System.out.println("No mode");
            return;
        }
        count = 0;
        for (int i = 0; i < s.length; i++) {
            count = (i > 0 && s[i] == s[i - 1]) ? count + 1 : 1;
            if (count == best) System.out.print(s[i] + " ");
        }
        System.out.println();
    }

    static void linearSearch(int[] a, int key) {
        int comparisons = 0;
        for (int i = 0; i < a.length; i++) {
            comparisons++;
            if (a[i] == key) {
                System.out.println("Linear search: position " + (i + 1)
                        + " (original array), comparisons " + comparisons);
                return;
            }
        }
        System.out.println("Linear search: not found, comparisons " + comparisons);
    }

    static void binarySearch(int[] s, int key) {
        int low = 0, high = s.length - 1, comparisons = 0;
        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;
            if (s[mid] == key) {
                System.out.println("Binary search: position " + (mid + 1)
                        + " (sorted array), comparisons " + comparisons);
                return;
            }
            if (s[mid] < key) low = mid + 1;
            else high = mid - 1;
        }
        System.out.println("Binary search: not found, comparisons " + comparisons);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Size must be positive");
            return;
        }
        int[] a = new int[n];
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        int[] s = sortedCopy(a);
        System.out.println("Minimum : " + s[0]);
        System.out.println("Maximum : " + s[n - 1]);
        System.out.printf("Mean    : %.2f%n", mean(a));
        System.out.printf("Median  : %.2f%n", median(s));
        printMode(s);

        System.out.print("Enter value to search: ");
        int key = sc.nextInt();
        linearSearch(a, key);
        binarySearch(s, key);
        sc.close();
    }
}
