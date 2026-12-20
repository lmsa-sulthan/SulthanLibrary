# `SulthanLibrary.sorting`

Utility classes providing six classic comparison sorting algorithms for primitive numeric arrays (`int[]`, `long[]`, `float[]`, and `double[]`).

All classes are `final` with private constructors, sort arrays in ascending order, and safely return immediately on `null`, empty, or single-element arrays.

## Summary

| Class | Best | Average | Worst | Extra Space | Stable |
|-------|------|---------|-------|-------------|--------|
| `BubbleSort` | O(n) | O(n^2) | O(n^2) | O(1) | Yes |
| `SelectionSort` | O(n^2) | O(n^2) | O(n^2) | O(1) | No |
| `InsertionSort` | O(n) | O(n^2) | O(n^2) | O(1) | Yes |
| `ShellSort` | O(n log n) | varies | O(n^2) | O(1) | No |
| `MergeSort` | O(n log n) | O(n log n) | O(n log n) | O(n) | Yes |
| `QuickSort` | O(n log n) | O(n log n) | O(n^2) | O(log n) | No |

## Methods

Every class exposes:

```java
public static void sort(int[] array)
public static void sort(long[] array)
public static void sort(float[] array)
public static void sort(double[] array)
```

`QuickSort` additionally exposes range sorting and Lomuto partitioning for each primitive type:

```java
public static void sort(int[] array, int low, int high)
public static int partition(int[] array, int low, int high)
```

(and matching overloads for `long[]`, `float[]`, and `double[]`).

## Implementation Notes

- **BubbleSort**: exits early if a full pass completes with zero swaps.
- **SelectionSort**: skips the swap when the minimum element is already in place.
- **ShellSort**: uses Shell's halving gap sequence (`n/2, n/4, ..., 1`).
- **MergeSort**: allocates one reusable temporary buffer per `sort()` call rather than per recursion step.
- **QuickSort**: recurses only on the smaller partition and loops on the larger one, bounding recursion depth to O(log n).
