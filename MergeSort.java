package algo_pro;


import java.util.Scanner;

public class MergeSort {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();

        int[] array = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        System.out.println("Original Array:");
        printArray(array);

        int[] result = mergeSort(array);

        System.out.println("\nSorted Array:");
        printArray(result);

    }

    public static int[] mergeSort(int[] array) {
        int length = array.length; //Calculates the length of the input array.
        if (length > 1) {
            int mid = length / 2; //Calculates the middle index of the array.

            int[] left = new int[mid]; //Creates a new array to hold the left half of the original array.
            int[] right = new int[length - mid]; //Creates a new array to hold the right half of the original array.

         // System.arraycopy(obj scr, int scr pos, obj des, int des pos, length);   
         
            System.arraycopy(array, 0, left, 0, mid); //start from 0 to mid  
            //array: This is the source array from which elements are to be copied.
            //0: This is the starting index in the array from where elements are to be copied. In this case, it represents the beginning of the array (left half).
            //left: This is the destination array where elements will be copied.
            //0: This is the starting index in the left array where elements will be copied. In this case, it represents the beginning of the left array.
            //mid: This is the number of elements to be copied. It represents the length of the left half of the array.
            
            System.arraycopy(array, mid, right, 0, length - mid); //start from mid+1 to the end
        //System.arraycopy(array, mid + 1, right, 0, length - mid - 1); and it can be like this    
            //array: This is the source array from which elements are to be copied.
            //mid: This is the starting index in the array from where elements are to be copied. In this case, it represents the beginning of the right half of the array.
            //right: This is the destination array where elements will be copied.
            //0: This is the starting index in the right array where elements will be copied. In this case, it represents the beginning of the right array.
            //length - mid: This is the number of elements to be copied. It calculates the length of the right half of the array.

            left = mergeSort(left); //Recursively calls mergeSort on the left half of the array.
            right = mergeSort(right); //Recursively calls mergeSort on the right half of the array.

            return merge(left, right); //combine
        } else {
            return array; //eturns the array as is if its length is 1 or less (base case).
        }
    }

    public static int[] merge(int[] left, int[] right) {
        int leftLength = left.length; //Retrieves the length of the left array
        int rightLength = right.length; //Retrieves the length of the right array
        int[] result = new int[leftLength + rightLength]; //Creates a new array (result) to store the merged elements.
        int i = 0, j = 0, k = 0;

        while (i < leftLength && j < rightLength) { //Compares elements from the left and right arrays and inserts the smaller element into the result array
            if (left[i] <= right[j]) { // If the element from the left array is smaller or equal, insert it into the result array and increment both left and result indices
                result[k++] = left[i++];
            }
            else {
                result[k++] = right[j++]; // If the element from the right array is smaller, insert it into the result array and increment both right and result indices.
            }
        }

        //The purpose of these two while loops is to handle the case where one of the arrays has more elements than the other after the initial merging process. By copying the remaining elements, the algorithm ensures that all elements are considered and placed in the correct order in the result array.
        
        while (i < leftLength) {
            result[k++] = left[i++];
        }

        while (j < rightLength) {
            result[k++] = right[j++];
        }

        return result;
    }

    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(" "); // adds a space after the element if it is not the last element in the array.
            }
        }
        System.out.println();
    }
}








/*  package algo_pro;

import java.util.Scanner;

public class MergeSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();

        int[] array = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        System.out.println("Original Array:");
        printArray(array);

        mergeSortAndPrint(array);

        System.out.println("\nSorted Array:");
        printArray(array);
    }

    public static void mergeSortAndPrint(int[] array) {
        int length = array.length;
        if (length > 1) {
            int mid = length / 2;

            int[] left = new int[mid];
            int[] right = new int[length - mid];

            System.arraycopy(array, 0, left, 0, mid);
            System.arraycopy(array, mid, right, 0, length - mid);

            System.out.println("\nIntermediate Steps:");

            System.out.println("\nLeft Array:");
            printArray(left);

            System.out.println("\nRight Array:");
            printArray(right);

            mergeSortAndPrint(left);
            mergeSortAndPrint(right);

            mergeAndPrint(array, left, right);
        }
    }

    public static void mergeAndPrint(int[] array, int[] left, int[] right) {
        int leftLength = left.length;
        int rightLength = right.length;
        int i = 0, j = 0, k = 0;

        while (i < leftLength && j < rightLength) {
            if (left[i] <= right[j]) {
                array[k++] = left[i++];
            } else {
                array[k++] = right[j++];
            }
        }

        while (i < leftLength) {
            array[k++] = left[i++];
        }

        while (j < rightLength) {
            array[k++] = right[j++];
        }

        // Correct the printing location
        System.out.println("\nMerged Array:");
        printArray(array);
    }

    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
*/