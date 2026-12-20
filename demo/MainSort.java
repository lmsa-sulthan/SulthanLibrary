import SulthanLibrary.sorting.BubbleSort;
import SulthanLibrary.sorting.InsertionSort;
import SulthanLibrary.sorting.MergeSort;
import SulthanLibrary.sorting.QuickSort;
import SulthanLibrary.sorting.SelectionSort;
import SulthanLibrary.sorting.ShellSort;

import java.util.Arrays;

public class MainSort {
    public static void main(String[] args) {
        int[] random = {5, 2, 9, 1, 5, 6};
        System.out.println("Random        : " + Arrays.toString(random));
        runAll(random);

        System.out.println();
        int[] reversed = {5, 4, 3, 2, 1};
        System.out.println("Reversed      : " + Arrays.toString(reversed));
        runAll(reversed);

        System.out.println();
        int[] sorted = {1, 2, 3, 4, 5};
        System.out.println("Already sorted: " + Arrays.toString(sorted));
        runAll(sorted);

        System.out.println();
        int[] negative = {-3, 0, -10, 7, -3};
        System.out.println("With negatives: " + Arrays.toString(negative));
        runAll(negative);

        System.out.println();
        System.out.println("== Other Primitive Types ==");

        long[] longs = {5000000000L, 12L, 750L};
        System.out.println("Long input    : " + Arrays.toString(longs));
        InsertionSort.sort(longs);
        System.out.println("InsertionSort : " + Arrays.toString(longs));

        double[] doubles = {3.5, 1.2, 9.9, 2.0};
        System.out.println("Double input  : " + Arrays.toString(doubles));
        MergeSort.sort(doubles);
        System.out.println("MergeSort     : " + Arrays.toString(doubles));

        float[] floats = {2.5f, 0.5f, 4.0f};
        System.out.println("Float input   : " + Arrays.toString(floats));
        ShellSort.sort(floats);
        System.out.println("ShellSort     : " + Arrays.toString(floats));

        System.out.println();
        System.out.println("== Edge Cases ==");

        int[] empty = {};
        applyAll(empty);
        System.out.println("Empty array   : " + Arrays.toString(empty));

        int[] single = {42};
        applyAll(single);
        System.out.println("Single element: " + Arrays.toString(single));

        applyAll(null);
        System.out.println("Null array    : handled safely");
    }

    private static void runAll(int[] input) {
        int[] a = input.clone();
        BubbleSort.sort(a);
        System.out.println("  Bubble      : " + Arrays.toString(a));

        int[] b = input.clone();
        SelectionSort.sort(b);
        System.out.println("  Selection   : " + Arrays.toString(b));

        int[] c = input.clone();
        InsertionSort.sort(c);
        System.out.println("  Insertion   : " + Arrays.toString(c));

        int[] d = input.clone();
        ShellSort.sort(d);
        System.out.println("  Shell       : " + Arrays.toString(d));

        int[] e = input.clone();
        MergeSort.sort(e);
        System.out.println("  Merge       : " + Arrays.toString(e));

        int[] f = input.clone();
        QuickSort.sort(f);
        System.out.println("  Quick       : " + Arrays.toString(f));
    }

    private static void applyAll(int[] array) {
        BubbleSort.sort(array);
        SelectionSort.sort(array);
        InsertionSort.sort(array);
        ShellSort.sort(array);
        MergeSort.sort(array);
        QuickSort.sort(array);
    }
}
