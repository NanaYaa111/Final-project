import java.util.Arrays;

/**
 * SortingAlgorithms
 * -----------------
 * This class contains the five sorting algorithms required by the project:
 *   1. Bubble Sort
 *   2. Selection Sort
 *   3. Insertion Sort
 *   4. Merge Sort
 *   5. Quick Sort
 *
 * Every method takes an integer array and RETURNS a sorted copy of it.
 * We sort a COPY (using Arrays.copyOf) so the user's original list is
 * not accidentally changed - this is a good habit called "not mutating
 * your input".
 */
public class SortingAlgorithms {

    /**
     * Bubble Sort.
     * Repeatedly steps through the array, compares NEIGHBOURING elements
     * and swaps them if they are in the wrong order. After each full pass,
     * the biggest remaining value "bubbles up" to its final position at
     * the end of the array.
     *
     * Time complexity: O(n^2) - simple but slow for large arrays.
     */
    public static int[] bubbleSort(int[] input) {
        int[] array = Arrays.copyOf(input, input.length); // work on a copy

        for (int pass = 0; pass < array.length - 1; pass++) {
            // After each pass, the last 'pass' elements are already sorted,
            // so we don't need to compare them again.
            for (int i = 0; i < array.length - 1 - pass; i++) {
                if (array[i] > array[i + 1]) {
                    // swap the two neighbours using a temporary variable
                    int temp = array[i];
                    array[i] = array[i + 1];
                    array[i + 1] = temp;
                }
            }
        }
        return array;
    }

    /**
     * Selection Sort.
     * Divides the array into a sorted part (front) and unsorted part (back).
     * On every pass it SELECTS the smallest value in the unsorted part and
     * swaps it into the next position of the sorted part.
     *
     * Time complexity: O(n^2).
     */
    public static int[] selectionSort(int[] input) {
        int[] array = Arrays.copyOf(input, input.length);

        for (int i = 0; i < array.length - 1; i++) {
            // Assume the element at position i is the smallest...
            int smallestIndex = i;

            // ...then check the rest of the array for anything smaller.
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[smallestIndex]) {
                    smallestIndex = j;
                }
            }

            // Swap the smallest value into position i.
            int temp = array[i];
            array[i] = array[smallestIndex];
            array[smallestIndex] = temp;
        }
        return array;
    }

    /**
     * Insertion Sort.
     * Works the way most people sort playing cards in their hand:
     * take the next card (element) and INSERT it into its correct place
     * among the cards you are already holding (the sorted front part).
     *
     * Time complexity: O(n^2), but very fast on small or nearly-sorted arrays.
     */
    public static int[] insertionSort(int[] input) {
        int[] array = Arrays.copyOf(input, input.length);

        // Start at index 1: a single element (index 0) is already "sorted".
        for (int i = 1; i < array.length; i++) {
            int current = array[i]; // the "card" we are inserting
            int j = i - 1;

            // Shift every bigger element one step to the right
            // to open up a gap for 'current'.
            while (j >= 0 && array[j] > current) {
                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = current; // drop 'current' into the gap
        }
        return array;
    }

    /**
     * Merge Sort.
     * A "divide and conquer" algorithm:
     *   1. DIVIDE the array into two halves.
     *   2. Recursively sort each half (a 1-element array is already sorted).
     *   3. MERGE the two sorted halves back together into one sorted array.
     *
     * Time complexity: O(n log n) - much faster than the O(n^2) sorts
     * on large arrays.
     */
    public static int[] mergeSort(int[] input) {
        int[] array = Arrays.copyOf(input, input.length);

        // Base case: 0 or 1 elements is already sorted.
        if (array.length <= 1) {
            return array;
        }

        // 1. Divide: split the array into a left half and a right half.
        int middle = array.length / 2;
        int[] left = Arrays.copyOfRange(array, 0, middle);
        int[] right = Arrays.copyOfRange(array, middle, array.length);

        // 2. Conquer: sort each half by calling mergeSort on it (recursion).
        left = mergeSort(left);
        right = mergeSort(right);

        // 3. Combine: merge the two sorted halves.
        return merge(left, right);
    }

    /**
     * Helper for mergeSort: combines two ALREADY SORTED arrays into one.
     * We compare the front items of both arrays and always take the
     * smaller one - like merging two sorted piles of cards.
     */
    private static int[] merge(int[] left, int[] right) {
        int[] result = new int[left.length + right.length];
        int l = 0; // position in the left array
        int r = 0; // position in the right array
        int k = 0; // position in the result array

        // Take the smaller front element from left or right.
        while (l < left.length && r < right.length) {
            if (left[l] <= right[r]) {
                result[k++] = left[l++];
            } else {
                result[k++] = right[r++];
            }
        }

        // One of the arrays may still have leftovers - copy them over.
        while (l < left.length) {
            result[k++] = left[l++];
        }
        while (r < right.length) {
            result[k++] = right[r++];
        }

        return result;
    }

    /**
     * Quick Sort.
     * Another "divide and conquer" algorithm:
     *   1. Pick one element called the PIVOT (we use the last element).
     *   2. PARTITION: move everything smaller than the pivot to its left
     *      and everything bigger to its right. The pivot is now in its
     *      final sorted position.
     *   3. Recursively quick-sort the left part and the right part.
     *
     * Time complexity: O(n log n) on average.
     */
    public static int[] quickSort(int[] input) {
        int[] array = Arrays.copyOf(input, input.length);
        quickSortHelper(array, 0, array.length - 1);
        return array;
    }

    /**
     * Helper for quickSort: sorts the section of 'array' between
     * index 'low' and index 'high' (inclusive).
     */
    private static void quickSortHelper(int[] array, int low, int high) {
        // Only keep going while the section has more than one element.
        if (low < high) {
            // Put the pivot in its correct place and get its position.
            int pivotIndex = partition(array, low, high);

            // Sort the part BEFORE the pivot and the part AFTER the pivot.
            quickSortHelper(array, low, pivotIndex - 1);
            quickSortHelper(array, pivotIndex + 1, high);
        }
    }

    /**
     * Helper for quickSort: uses the LAST element of the section as the
     * pivot, moves smaller elements to the left side, then places the
     * pivot between the smaller and bigger elements.
     *
     * @return the final index of the pivot
     */
    private static int partition(int[] array, int low, int high) {
        int pivot = array[high]; // choose the last element as the pivot
        int i = low - 1;         // boundary of the "smaller than pivot" zone

        for (int j = low; j < high; j++) {
            if (array[j] < pivot) {
                // Grow the "smaller" zone and swap array[j] into it.
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        // Place the pivot right after the "smaller" zone.
        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return i + 1; // the pivot now lives at index i + 1
    }
}
