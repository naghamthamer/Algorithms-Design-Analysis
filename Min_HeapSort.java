package algo_pro;

import java.util.Scanner;

public class Min_HeapSort {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the Tree: ");
        int size = scanner.nextInt();
        int[] heap = new int[size];
        System.out.println("Enter the elements of the heap: ");
        for (int i = 0; i < size; i++) {
            heap[i] = scanner.nextInt();
        }
        buildMinHeap(heap, size);

        System.out.println("Min Heap: ");
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
    }

    public static void buildMinHeap(int[] heap, int size) {
        for (int i = size / 2 - 1; i >= 0; i--) {
            minHeapify(heap, i, size);
        }
    }

    public static void minHeapify(int[] heap, int i, int size) {
        int smallest = i;
        int leftChild = 2 * i + 1;
        int rightChild = 2 * i + 2;

        // Check if the left child is smaller than the current node
        if (leftChild < size && heap[leftChild] < heap[smallest])
            smallest = leftChild;

        // Check if the right child is smaller than the current smallest
        if (rightChild < size && heap[rightChild] < heap[smallest])
            smallest = rightChild;

        // If the smallest element is not the current node, swap the elements
        if (smallest != i) {
            swap(heap, i, smallest);
            // Recursively call minHeapify on the affected subtree
            minHeapify(heap, smallest, size);
        }
    }

    public static void swap(int[] heap, int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
}
