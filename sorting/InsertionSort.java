package SulthanLibrary.sorting;

/**
 * In-place Insertion Sort growing a sorted prefix one element at a time.
 * Supports {@code int[]}, {@code long[]}, {@code float[]}, and {@code double[]}.
 */
public final class InsertionSort {

    private InsertionSort() {
    }

    /** Sorts an {@code int} array in ascending order. */
    public static void sort(int[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }

    /** Sorts a {@code long} array in ascending order. */
    public static void sort(long[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        for (int i = 1; i < array.length; i++) {
            long key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }

    /** Sorts a {@code float} array in ascending order. */
    public static void sort(float[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        for (int i = 1; i < array.length; i++) {
            float key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }

    /** Sorts a {@code double} array in ascending order. */
    public static void sort(double[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        for (int i = 1; i < array.length; i++) {
            double key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }
}
