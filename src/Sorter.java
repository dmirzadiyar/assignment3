import java.util.Arrays;
import java.util.Random;

public class Sorter {
    public void basicSort(int[] arr) {
        insertion_sort(arr);
    }

    public void advancedSort(int[] arr) {
        int[] sorted = merge_sort(arr);
        System.arraycopy(sorted, 0 ,arr, 0, arr.length);
    }

    public void printArray(int[] arr) {
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }

    public int[] generateRandomArray(int size) {
        Random random = new Random();
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(10000);
        }

        return arr;
    }
    public int[] insertion_sort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while(j >= 0 && key < arr[j]) {
                arr[j+1] = arr[j];
                j -= 1;
            }
            arr[j + 1] = key;
        }
        return arr;
    }

    public int[] merge_sort(int[] arr) {
        if (arr.length <= 1) {return arr;}
        int mid = arr.length/2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);

        left = merge_sort(left);
        right = merge_sort(right);
        return merge(left, right);
    }

    public int[] merge(int[] left, int[] right) {
        int[] res = new int[left.length + right.length];
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {res[k] = left[i];k++;i++; }
            else { res[k] = right[j];k++;j++;}
        }

        while (i < left.length) {res[k] = left[i];k++;i++;}
        while (j < right.length) {res[k] = right[j];k++;j++;}

        return res;
    }
}
