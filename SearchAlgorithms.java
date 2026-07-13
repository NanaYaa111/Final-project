/**
 * SearchAlgorithms
 * ----------------
 * This class contains the two searching algorithms required by the project:
 *   1. Linear Search  - checks every element one by one, from start to end.
 *   2. Binary Search  - repeatedly cuts a SORTED array in half to find the target.
 *
 * Both methods return the INDEX (position) where the target was found,
 * or -1 if the target is not in the array. Returning -1 is a common
 * convention in programming for "not found".
 */
public class SearchAlgorithms {

    /**
     * Linear Search.
     * Walks through the array from the first element to the last,
     * comparing each element with the target.
     *
     * Works on ANY array (sorted or unsorted).
     * Time complexity: O(n) - in the worst case we look at every element.
     *
     * @param array  the array to search in
     * @param target the value we are looking for
     * @return the index of the target, or -1 if not found
     */
    public static int linearSearch(int[] array, int target) {
        // Look at each position i, one at a time
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i; // found it! return the position immediately
            }
        }
        return -1; // we reached the end without finding the target
    }

    /**
     * Binary Search.
     * IMPORTANT: this only works on a SORTED array!
     * (The UserInterface class sorts the array before calling this method.)
     *
     * How it works:
     *  - Keep track of the section we are searching using two pointers:
     *    'low' (start of section) and 'high' (end of section).
     *  - Look at the MIDDLE element of that section.
     *  - If the middle element is the target, we are done.
     *  - If the target is SMALLER, it can only be in the LEFT half.
     *  - If the target is BIGGER, it can only be in the RIGHT half.
     *  - Repeat until found or the section becomes empty.
     *
     * Time complexity: O(log n) - each step cuts the search area in half,
     * which is much faster than linear search on big arrays.
     *
     * @param array  a SORTED array to search in
     * @param target the value we are looking for
     * @return the index of the target, or -1 if not found
     */
    public static int binarySearch(int[] array, int target) {
        int low = 0;                 // first index of the search section
        int high = array.length - 1; // last index of the search section

        while (low <= high) {
            int mid = (low + high) / 2; // middle index of the section

            if (array[mid] == target) {
                return mid; // found the target at the middle position
            } else if (array[mid] < target) {
                low = mid + 1;  // target is bigger -> search the RIGHT half
            } else {
                high = mid - 1; // target is smaller -> search the LEFT half
            }
        }
        return -1; // the section became empty, so the target is not here
    }
}
