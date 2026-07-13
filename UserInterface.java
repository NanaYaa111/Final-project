import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * UserInterface (the MAIN class - run this one!)
 * ----------------------------------------------
 * This class talks to the user through the console. It:
 *   - Shows a menu (Search / Sort / Exit) in a loop.
 *   - Reads a list of integers from the user.
 *   - Calls the SearchAlgorithms or SortingAlgorithms class to do the work.
 *   - Only stops when the user chooses Exit.
 *
 * Compile:  javac UserInterface.java SearchAlgorithms.java SortingAlgorithms.java
 * Run:      java UserInterface
 */
public class UserInterface {

    // One Scanner shared by the whole program to read the user's input.
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println(" Welcome to the Searching & Sorting Program!");
        System.out.println("==============================================");

        // This 'while (true)' loop keeps the program running until the
        // user picks the Exit option, where we use 'return' to leave main.
        while (true) {
            System.out.println("\n--------- MAIN MENU ---------");
            System.out.println("1. Perform Searching");
            System.out.println("2. Perform Sorting");
            System.out.println("3. Exit");

            int choice = readInt("Enter your choice (1-3): ");

            if (choice == 1) {
                doSearching();
            } else if (choice == 2) {
                doSorting();
            } else if (choice == 3) {
                System.out.println("\nGoodbye! Thanks for using the program.");
                return; // leaving main() ends the program
            } else {
                System.out.println("Invalid choice. Please enter 1, 2 or 3.");
            }
        }
    }

    /**
     * Handles the whole SEARCHING flow:
     * get the list, choose the algorithm, get the target, show the result.
     */
    private static void doSearching() {
        int[] numbers = readIntArray();

        System.out.println("\nWhich search algorithm do you want?");
        System.out.println("1. Linear Search");
        System.out.println("2. Binary Search");
        int algorithmChoice = readInt("Enter your choice (1-2): ");

        if (algorithmChoice != 1 && algorithmChoice != 2) {
            System.out.println("Invalid choice. Going back to the main menu.");
            return;
        }

        int target = readInt("Enter the value to search for: ");

        int foundIndex;
        if (algorithmChoice == 1) {
            // Linear search works on the list exactly as the user typed it.
            foundIndex = SearchAlgorithms.linearSearch(numbers, target);
            System.out.println("\nUsing Linear Search on: " + Arrays.toString(numbers));
        } else {
            // Binary search NEEDS a sorted array, so we sort it first
            // (the assignment note reminds us about this!).
            int[] sorted = SortingAlgorithms.mergeSort(numbers);
            System.out.println("\nBinary Search needs a sorted list.");
            System.out.println("Sorted list: " + Arrays.toString(sorted));
            foundIndex = SearchAlgorithms.binarySearch(sorted, target);
        }

        if (foundIndex == -1) {
            System.out.println("Result: " + target + " was NOT found in the list.");
        } else {
            System.out.println("Result: " + target + " was found at index "
                    + foundIndex + " (position " + (foundIndex + 1) + ").");
        }
    }

    /**
     * Handles the whole SORTING flow:
     * get the list, choose the algorithm, show the sorted list.
     */
    private static void doSorting() {
        int[] numbers = readIntArray();

        System.out.println("\nWhich sorting algorithm do you want?");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        System.out.println("3. Insertion Sort");
        System.out.println("4. Merge Sort");
        System.out.println("5. Quick Sort");
        int algorithmChoice = readInt("Enter your choice (1-5): ");

        int[] sorted;
        String algorithmName;

        // Call the matching method from the SortingAlgorithms class.
        switch (algorithmChoice) {
            case 1:
                sorted = SortingAlgorithms.bubbleSort(numbers);
                algorithmName = "Bubble Sort";
                break;
            case 2:
                sorted = SortingAlgorithms.selectionSort(numbers);
                algorithmName = "Selection Sort";
                break;
            case 3:
                sorted = SortingAlgorithms.insertionSort(numbers);
                algorithmName = "Insertion Sort";
                break;
            case 4:
                sorted = SortingAlgorithms.mergeSort(numbers);
                algorithmName = "Merge Sort";
                break;
            case 5:
                sorted = SortingAlgorithms.quickSort(numbers);
                algorithmName = "Quick Sort";
                break;
            default:
                System.out.println("Invalid choice. Going back to the main menu.");
                return;
        }

        System.out.println("\nOriginal list: " + Arrays.toString(numbers));
        System.out.println("Sorted with " + algorithmName + ": " + Arrays.toString(sorted));
    }

    /**
     * Asks the user how many numbers they want to enter, then reads
     * each number one by one and stores them in an array.
     *
     * @return the array of integers the user typed
     */
    private static int[] readIntArray() {
        int count = readInt("\nHow many numbers do you want to enter? ");

        // Keep asking until we get a sensible amount (at least 1).
        while (count <= 0) {
            System.out.println("Please enter a number greater than 0.");
            count = readInt("How many numbers do you want to enter? ");
        }

        int[] numbers = new int[count];
        for (int i = 0; i < count; i++) {
            numbers[i] = readInt("Enter number " + (i + 1) + ": ");
        }
        return numbers;
    }

    /**
     * Safely reads ONE integer from the user.
     * If the user types something that is not a whole number (like "abc"),
     * Scanner would normally crash with an InputMismatchException.
     * We catch that exception, show a friendly message, and ask again.
     *
     * @param prompt the message shown to the user
     * @return the integer the user entered
     */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("That is not a valid whole number. Try again.");
                scanner.next(); // throw away the bad input so we don't loop forever
            }
        }
    }
}
