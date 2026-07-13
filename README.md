# Java Console-Based Searching and Sorting Program

A command-line Java application that lets the user choose between **searching**
and **sorting** operations on a list of integers. The program keeps showing
the menu until the user chooses **Exit**.

## Files

| File | What it does |
|------|--------------|
| `UserInterface.java` | The main class. Shows the menu, reads the user's numbers, and calls the other two classes. **Run this one.** |
| `SearchAlgorithms.java` | Contains Linear Search and Binary Search. |
| `SortingAlgorithms.java` | Contains Bubble, Selection, Insertion, Merge, and Quick Sort. |

(The `.py` files are a separate earlier Python project — the bus ticket
booking system — and are not part of the Java program.)

## How to compile and run

Open a terminal in this folder and run:

```bash
javac UserInterface.java SearchAlgorithms.java SortingAlgorithms.java
java UserInterface
```

## How the program flows

1. The main menu asks: Searching, Sorting, or Exit.
2. You enter how many numbers you want, then type each number.
3. **Searching:** choose Linear or Binary Search, then enter the value to
   find. Binary Search needs a sorted list, so the program sorts your list
   first and shows you the sorted version before searching.
4. **Sorting:** choose one of the five algorithms and the program prints
   your original list and the sorted list.
5. The menu appears again until you choose Exit.

## Quick algorithm cheat-sheet (useful for your defense!)

| Algorithm | Idea in one sentence | Speed |
|-----------|---------------------|-------|
| Linear Search | Check every element one by one. | O(n) |
| Binary Search | Cut a **sorted** list in half repeatedly. | O(log n) |
| Bubble Sort | Swap neighbouring pairs until the big values "bubble" to the end. | O(n²) |
| Selection Sort | Repeatedly select the smallest remaining value and put it in front. | O(n²) |
| Insertion Sort | Insert each new value into its correct spot, like sorting cards in your hand. | O(n²) |
| Merge Sort | Split in half, sort each half, then merge the sorted halves. | O(n log n) |
| Quick Sort | Pick a pivot, put smaller values left and bigger values right, repeat. | O(n log n) average |
