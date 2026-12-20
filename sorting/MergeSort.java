package SulthanLibrary.sorting;

/**
 * Stable top-down Merge Sort running in O(n log n) worst-case time
 * with O(n) auxiliary buffer space.
 * Supports {@code int[]}, {@code long[]}, {@code float[]}, and {@code double[]}.
 */
public final class MergeSort {

    private MergeSort() {
    }

    /** Sorts an {@code int} array in ascending order. */
    public static void sort(int[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        int[] buffer = new int[array.length];
        sortRange(array, buffer, 0, array.length - 1);
    }

    private static void sortRange(int[] array, int[] buffer, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        sortRange(array, buffer, left, mid);
        sortRange(array, buffer, mid + 1, right);
        merge(array, buffer, left, mid, right);
    }

    private static void merge(int[] array, int[] buffer, int left, int mid, int right) {
        System.arraycopy(array, left, buffer, left, right - left + 1);
        int i = left;
        int j = mid + 1;
        int k = left;
        while (i <= mid && j <= right) {
            if (buffer[i] <= buffer[j]) {
                array[k++] = buffer[i++];
            } else {
                array[k++] = buffer[j++];
            }
        }
        while (i <= mid) {
            array[k++] = buffer[i++];
        }
    }

    /** Sorts a {@code long} array in ascending order. */
    public static void sort(long[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        long[] buffer = new long[array.length];
        sortRange(array, buffer, 0, array.length - 1);
    }

    private static void sortRange(long[] array, long[] buffer, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        sortRange(array, buffer, left, mid);
        sortRange(array, buffer, mid + 1, right);
        merge(array, buffer, left, mid, right);
    }

    private static void merge(long[] array, long[] buffer, int left, int mid, int right) {
        System.arraycopy(array, left, buffer, left, right - left + 1);
        int i = left;
        int j = mid + 1;
        int k = left;
        while (i <= mid && j <= right) {
            if (buffer[i] <= buffer[j]) {
                array[k++] = buffer[i++];
            } else {
                array[k++] = buffer[j++];
            }
        }
        while (i <= mid) {
            array[k++] = buffer[i++];
        }
    }

    /** Sorts a {@code float} array in ascending order. */
    public static void sort(float[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        float[] buffer = new float[array.length];
        sortRange(array, buffer, 0, array.length - 1);
    }

    private static void sortRange(float[] array, float[] buffer, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        sortRange(array, buffer, left, mid);
        sortRange(array, buffer, mid + 1, right);
        merge(array, buffer, left, mid, right);
    }

    private static void merge(float[] array, float[] buffer, int left, int mid, int right) {
        System.arraycopy(array, left, buffer, left, right - left + 1);
        int i = left;
        int j = mid + 1;
        int k = left;
        while (i <= mid && j <= right) {
            if (buffer[i] <= buffer[j]) {
                array[k++] = buffer[i++];
            } else {
                array[k++] = buffer[j++];
            }
        }
        while (i <= mid) {
            array[k++] = buffer[i++];
        }
    }

    /** Sorts a {@code double} array in ascending order. */
    public static void sort(double[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        double[] buffer = new double[array.length];
        sortRange(array, buffer, 0, array.length - 1);
    }

    private static void sortRange(double[] array, double[] buffer, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        sortRange(array, buffer, left, mid);
        sortRange(array, buffer, mid + 1, right);
        merge(array, buffer, left, mid, right);
    }

    private static void merge(double[] array, double[] buffer, int left, int mid, int right) {
        System.arraycopy(array, left, buffer, left, right - left + 1);
        int i = left;
        int j = mid + 1;
        int k = left;
        while (i <= mid && j <= right) {
            if (buffer[i] <= buffer[j]) {
                array[k++] = buffer[i++];
            } else {
                array[k++] = buffer[j++];
            }
        }
        while (i <= mid) {
            array[k++] = buffer[i++];
        }
    }
}
