package algo_pro;

import java.util.Scanner;

public class Max_HeapSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input the size of the heap
        System.out.print("Enter the size of the Tree: ");
        int size = scanner.nextInt();

        // Create an array to represent the heap
        int[] heap = new int[size];

        // Input elements for the heap
        System.out.println("Enter the elements of the heap: ");
        for (int i = 0; i < size; i++) {
            heap[i] = scanner.nextInt();
        }

        // Build a Max Heap from the given array
        buildMaxHeap(heap, size);

        // Display the Max Heap
        System.out.println("Max Heap: ");
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
    }

    // Function to build a Max Heap from an array
    public static void buildMaxHeap(int[] heap, int size) {
        for (int i = size / 2 - 1; i >= 0; i--) {
            // Starting from the last non-leaf node, perform Max Heapify on each node
            maxHeapify(heap, i, size);
        }
    }

    // Function to maintain the Max Heap property
    public static void maxHeapify(int[] heap, int i, int size) {
        int largest = i;
        int leftChild = 2 * i + 1; //Calculates the index of the left child.
        int rightChild = 2 * i + 2; //Calculates the index of the right child.

        // Check if the left child is larger than the current node
        if (leftChild < size && heap[leftChild] > heap[largest])
            largest = leftChild;

        // Check if the right child is larger than the current largest
        if (rightChild < size && heap[rightChild] > heap[largest])
            largest = rightChild;

        // If the largest element is not the current node, swap the elements
        if (largest != i) {
            swap(heap, i, largest);

            // Recursively call maxHeapify on the affected subtree
            maxHeapify(heap, largest, size);
        }
    }

    // Function to swap two elements in an array
    public static void swap(int[] heap, int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
}
// heap is complete binary tree .... max and min O(nlogn)
// space O(1) "inplace"





/*  package algo_pro;

import java.util.Scanner;

public class Max_HeapSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input the size of the heap
        System.out.print("Enter the size of the Tree: ");
        int size = scanner.nextInt();

        // Create an array to represent the heap
        int[] heap = new int[size];

        // Input elements for the heap
        System.out.println("Enter the elements of the heap: ");
        for (int i = 0; i < size; i++) {
            heap[i] = scanner.nextInt();
        }

        // Build a Max Heap from the given array
        buildMaxHeap(heap, size);

        // Display the Max Heap at each step
        System.out.println("\nMax Heap after each step: ");
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
    }

    // Function to build a Max Heap from an array
    public static void buildMaxHeap(int[] heap, int size) {
        for (int i = size / 2 - 1; i >= 0; i--) {
            // Starting from the last non-leaf node, perform Max Heapify on each node
            maxHeapify(heap, i, size);

            // Display the Max Heap after each iteration
            System.out.println("\nHeap after Max Heapify at index " + i + ": ");
            for (int j = 0; j < size; j++) {
                System.out.print(heap[j] + " ");
            }
        }
    }

    // Function to maintain the Max Heap property
    public static void maxHeapify(int[] heap, int i, int size) {
        int largest = i;
        int leftChild = 2 * i + 1; //Calculates the index of the left child.
        int rightChild = 2 * i + 2; //Calculates the index of the right child.

        // Check if the left child is larger than the current node
        if (leftChild < size && heap[leftChild] > heap[largest])
            largest = leftChild;

        // Check if the right child is larger than the current largest
        if (rightChild < size && heap[rightChild] > heap[largest])
            largest = rightChild;

        // If the largest element is not the current node, swap the elements
        if (largest != i) {
            swap(heap, i, largest);

            // Recursively call maxHeapify on the affected subtree
            maxHeapify(heap, largest, size);
        }
    }

    // Function to swap two elements in an array
    public static void swap(int[] heap, int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
}
*/