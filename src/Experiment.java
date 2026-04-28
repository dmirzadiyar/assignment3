import java.util.Arrays;

public class Experiment {
    private Sorter sorter;
    private Searcher searcher;

    public Experiment(Sorter sorter, Searcher searcher) {
        this.sorter = sorter;
        this.searcher = searcher;
    }

    public long measureSortTime(int[] arr, String type) {
        int[] copy = Arrays.copyOf(arr, arr.length);

        long start = System.nanoTime();

        if (type.equalsIgnoreCase("basic")) {
            sorter.basicSort(copy);
        } else if (type.equalsIgnoreCase("advanced")) {
            sorter.advancedSort(copy);
        }

        long end = System.nanoTime();

        return end - start;
    }

    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();

        searcher.search(arr, target);

        long end = System.nanoTime();

        return end - start;
    }

    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000};

        System.out.println("Sorting and Searching Algorithm Analysis System");
        System.out.println("Basic Sort: Insertion Sort");
        System.out.println("Advanced Sort: Merge Sort");
        System.out.println("Search: Binary Search");
        System.out.println();

        for (int size : sizes) {
            int[] randomArray = sorter.generateRandomArray(size);

            int[] sortedArray = Arrays.copyOf(randomArray, randomArray.length);
            Arrays.sort(sortedArray);

            System.out.println("Array size: " + size);
            System.out.println("--------------------------------");

            long insertionRandomTime = measureSortTime(randomArray, "basic");
            long mergeRandomTime = measureSortTime(randomArray, "advanced");

            long insertionSortedTime = measureSortTime(sortedArray, "basic");
            long mergeSortedTime = measureSortTime(sortedArray, "advanced");

            int target = sortedArray[sortedArray.length / 2];
            long binarySearchTime = measureSearchTime(sortedArray, target);

            System.out.println("Random array:");
            System.out.println("Insertion Sort: " + insertionRandomTime + " ns");
            System.out.println("Merge Sort: " + mergeRandomTime + " ns");

            System.out.println();

            System.out.println("Sorted array:");
            System.out.println("Insertion Sort: " + insertionSortedTime + " ns");
            System.out.println("Merge Sort: " + mergeSortedTime + " ns");

            System.out.println();

            System.out.println("Binary Search:");
            System.out.println("Target: " + target);
            System.out.println("Time: " + binarySearchTime + " ns");

            System.out.println();
        }
    }
}