# sorting-algorithms-java
Java implementation of five sorting algorithms — selection sort, merge sort, heap sort, and two quicksort variants — with operation counters to benchmark and compare performance.
# Sorting Algorithms in Java

A Java project implementing five classic sorting algorithms with built-in 
operation counters to benchmark and compare the number of comparisons 
each algorithm performs on the same input.

## Algorithms Implemented

| Algorithm | Average Time | Worst Case | Space |
|-----------|-------------|------------|-------|
| Selection Sort | O(n²) | O(n²) | O(1) |
| Merge Sort | O(n log n) | O(n log n) | O(n) |
| Heap Sort | O(n log n) | O(n log n) | O(1) |
| QuickSort (first pivot) | O(n log n) | O(n²) | O(1) |
| QuickSort (random pivot) | O(n log n) | O(n²) | O(n) |

## How it works

Each sorting class tracks its own operation count via a static counter. 
After sorting, the driver prints the sorted array and the total number 
of comparisons made — allowing direct performance comparison across 
algorithms on identical input.

The randomized quicksort variant avoids worst-case O(n²) behavior on 
already-sorted input by selecting a random pivot instead of always 
using the first element.

## Tech Stack

- Language: Java
- Build: javac / command line

## Getting Started

**Requirements:** Java JDK installed.

**Compile:**
```bash
javac *.java
```

**Run:**
```bash
java SortDriver <input_file>
```

**Example:**
```bash
java SortDriver numbers.txt
```

**Then select an algorithm:**
selection-sort (s)  merge-sort (m)  heap-sort (h)
quick-sort-fp (q)  quick-sort-rp (r)
Enter a command: m

## Project Structure
├── SortDriver.java                        # Entry point and menu
├── SelectionSort.java                     # O(n²) selection sort
├── MergeSort.java                         # O(n log n) merge sort
├── HeapSort.java                          # O(n log n) heap sort
├── QuickSort_WithFirstElementAsPivot.java # Quicksort, first element pivot
└── Randomized_Quick_Sort.java             # Quicksort, random pivot


