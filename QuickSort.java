
package algo_pro;

import java.util.Arrays;
import java.util.Scanner;

public class QuickSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the array length: ");
        int length = scanner.nextInt();
        int[] array = new int[length];
        System.out.println("Enter the array elements: ");
        for (int i = 0; i < length; i++) {
            array[i] = scanner.nextInt();
        }
        quickSort(array, 0, length - 1);
        System.out.println("Sorted array: " + Arrays.toString(array));
    }

    public static void quickSort(int[] array, int left, int right) {
        if (left < right) {
            // Find the pivot element and partition the array
            int pivotIndex = partition(array, left, right);
            // Recursively sort the left and right subarrays
            quickSort(array, left, pivotIndex - 1);
            quickSort(array, pivotIndex + 1, right);
        }
    }

    public static int partition(int[] array, int left, int right) {
        int pivot = array[left]; // Choose the leftmost element as the pivot
        int i = left + 1; // Index for elements less than or equal to the pivot
        int j = right; // Index for elements greater than the pivot

        while (i <= j) {
            if (array[i] <= pivot) {
                i++; // Move the index to the right if the element is less than or equal to the pivot
            } else if (array[j] > pivot) {
                j--; // Move the index to the left if the element is greater than the pivot
            } else {
                // Swap the elements at indices i and j if they are in the wrong order
                swap(array, i, j);
                i++;
                j--;
            }
        }

        // Place the pivot element in its correct position
        swap(array, left, j);

        return j; // Return the index of the pivot element
    }

    public static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}

