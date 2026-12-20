package SulthanLibrary.sorting;

/**
 * In-place Quick Sort using Lomuto partitioning and tail-call elimination
 * on the larger partition to keep recursion depth O(log n).
 * Supports {@code int[]}, {@code long[]}, {@code float[]}, and {@code double[]}.
 */
public final class QuickSort {

    private QuickSort() {
    }

    /** Sorts an {@code int} array in ascending order. */
    public static void sort(int[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        sort(array, 0, array.length - 1);
    }

    /** Sorts a subarray of {@code int} values between {@code low} and {@code high} inclusive. */
    public static void sort(int[] array, int low, int high) {
        while (low < high) {
            int pivotIndex = partition(array, low, high);
            if (pivotIndex - low < high - pivotIndex) {
                sort(array, low, pivotIndex - 1);
                low = pivotIndex + 1;
            } else {
                sort(array, pivotIndex + 1, high);
                high = pivotIndex - 1;
            }
        }
    }

    /** Partitions {@code array[low..high]} around the last element and returns its final index. */
    public static int partition(int[] array, int low, int high) {
        int pivot = array[high];
        int store = low;
        for (int i = low; i < high; i++) {
            if (array[i] < pivot) {
                swap(array, store, i);
                store++;
            }
        }
        swap(array, store, high);
        return store;
    }

    private static void swap(int[] array, int a, int b) {
        int temp = array[a];
        array[a] = array[b];
        array[b] = temp;
    }

    /** Sorts a {@code long} array in ascending order. */
    public static void sort(long[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        sort(array, 0, array.length - 1);
    }

    /** Sorts a subarray of {@code long} values between {@code low} and {@code high} inclusive. */
    public static void sort(long[] array, int low, int high) {
        while (low < high) {
            int pivotIndex = partition(array, low, high);
            if (pivotIndex - low < high - pivotIndex) {
                sort(array, low, pivotIndex - 1);
                low = pivotIndex + 1;
            } else {
                sort(array, pivotIndex + 1, high);
                high = pivotIndex - 1;
            }
        }
    }

    /** Partitions {@code array[low..high]} around the last element and returns its final index. */
    public static int partition(long[] array, int low, int high) {
        long pivot = array[high];
        int store = low;
        for (int i = low; i < high; i++) {
            if (array[i] < pivot) {
                swap(array, store, i);
                store++;
            }
        }
        swap(array, store, high);
        return store;
    }

    private static void swap(long[] array, int a, int b) {
        long temp = array[a];
        array[a] = array[b];
        array[b] = temp;
    }

    /** Sorts a {@code float} array in ascending order. */
    public static void sort(float[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        sort(array, 0, array.length - 1);
    }

    /** Sorts a subarray of {@code float} values between {@code low} and {@code high} inclusive. */
    public static void sort(float[] array, int low, int high) {
        while (low < high) {
            int pivotIndex = partition(array, low, high);
            if (pivotIndex - low < high - pivotIndex) {
                sort(array, low, pivotIndex - 1);
                low = pivotIndex + 1;
            } else {
                sort(array, pivotIndex + 1, high);
                high = pivotIndex - 1;
            }
        }
    }

    /** Partitions {@code array[low..high]} around the last element and returns its final index. */
    public static int partition(float[] array, int low, int high) {
        float pivot = array[high];
        int store = low;
        for (int i = low; i < high; i++) {
            if (array[i] < pivot) {
                swap(array, store, i);
                store++;
            }
        }
        swap(array, store, high);
        return store;
    }

    private static void swap(float[] array, int a, int b) {
        float temp = array[a];
        array[a] = array[b];
        array[b] = temp;
    }

    /** Sorts a {@code double} array in ascending order. */
    public static void sort(double[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        sort(array, 0, array.length - 1);
    }

    /** Sorts a subarray of {@code double} values between {@code low} and {@code high} inclusive. */
    public static void sort(double[] array, int low, int high) {
        while (low < high) {
            int pivotIndex = partition(array, low, high);
            if (pivotIndex - low < high - pivotIndex) {
                sort(array, low, pivotIndex - 1);
                low = pivotIndex + 1;
            } else {
                sort(array, pivotIndex + 1, high);
                high = pivotIndex - 1;
            }
        }
    }

    /** Partitions {@code array[low..high]} around the last element and returns its final index. */
    public static int partition(double[] array, int low, int high) {
        double pivot = array[high];
        int store = low;
        for (int i = low; i < high; i++) {
            if (array[i] < pivot) {
                swap(array, store, i);
                store++;
            }
        }
        swap(array, store, high);
        return store;
    }

    private static void swap(double[] array, int a, int b) {
        double temp = array[a];
        array[a] = array[b];
        array[b] = temp;
    }
}
