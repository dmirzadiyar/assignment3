# Assignment 3: Sorting and Searching Algorithm Analysis System

## Project Overview

This project implements and compares three algorithms:

* **Basic Sorting Algorithm:** Insertion Sort
* **Advanced Sorting Algorithm:** Merge Sort
* **Searching Algorithm:** Binary Search

The purpose of this project is to analyze how different algorithms perform on arrays of different sizes and structures. Execution time is measured using `System.nanoTime()`.

---

## Algorithms Description

### 1. Insertion Sort

Insertion Sort builds the sorted array one element at a time by inserting each element into its correct position.

**Time Complexity:**

* Best Case: O(n)
* Average Case: O(n²)
* Worst Case: O(n²)

**Key Insight:**
Efficient for small or already sorted arrays.

---

### 2. Merge Sort

Merge Sort uses divide-and-conquer. It splits the array into halves, recursively sorts them, and merges them.

**Time Complexity:**

* Best Case: O(n log n)
* Average Case: O(n log n)
* Worst Case: O(n log n)

**Key Insight:**
More efficient than simple sorts for large datasets.

---

### 3. Binary Search

Binary Search works on sorted arrays. It repeatedly divides the search space in half.

**Time Complexity:**

* Best Case: O(1)
* Average Case: O(log n)
* Worst Case: O(log n)

**Key Insight:**
Much faster than linear search but requires sorted data.

---

## Experimental Results

| Array Size | Input Type | Insertion Sort (ns) | Merge Sort (ns) | Binary Search (ns) |
| ---------- | ---------- | ------------------- | --------------- | ------------------ |
| 10         | Random     | 12300               | 19700           | 4100               |
| 10         | Sorted     | 1100                | 7100            | 4100               |
| 100        | Random     | 47500               | 73800           | 1600               |
| 100        | Sorted     | 3200                | 76300           | 1600               |
| 1000       | Random     | 4502100             | 955200          | 9900               |
| 1000       | Sorted     | 28800               | 942600          | 9900               |

---

## Analysis

### Which sorting algorithm performed faster? Why?

Merge Sort performed faster on larger arrays because its time complexity is O(n log n), while Insertion Sort is O(n²).

---

### How does performance change with input size?

As input size increases:

* Insertion Sort becomes significantly slower
* Merge Sort grows much slower and remains efficient

---

### How does sorted vs unsorted data affect performance?

* Insertion Sort becomes very fast on sorted arrays (O(n))
* Merge Sort performance is almost unchanged

---

### Do the results match Big-O complexity?

Yes:

* Insertion Sort shows quadratic growth
* Merge Sort shows logarithmic-linear growth
* Binary Search remains very fast

---

### Which searching algorithm is more efficient? Why?

Binary Search is more efficient because it reduces the search space by half each step.

---

### Why does Binary Search require a sorted array?

Because it decides whether to go left or right based on order. Without sorting, this decision would be incorrect.

---

## Screenshots


![Output](docs/screenshots/output1.png)
![Output](docs/screenshots/output2.png)

---

## Reflection

In this assignment, I learned how algorithm efficiency depends on input size and structure. Simple algorithms like Insertion Sort can be fast on small or sorted data, but inefficient on large datasets.

I also learned that theoretical complexity (Big-O) matches practical results. Merge Sort consistently performed better for large inputs, while Binary Search showed extremely fast performance.

The main challenge was understanding how to measure execution time correctly and organizing the project using OOP principles.

---

## Project Structure

```
assignment2-sorting-searching/
├── src/
│   ├── Sorter.java
│   ├── Searcher.java
│   ├── Experiment.java
│   └── Main.java
├── docs/
│   └── screenshots/
├── README.md
```

---
