package algo_pro;
import java.util.Scanner;

public class MergeSort3 {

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
        int length = array.length;
        if (length > 1) {
            int mid1 = length / 3; // First midpoint
            int mid2 = 2 * length / 3; // Second midpoint /s closer to the end of the array, effectively creating a larger middle portion and a smaller right portion.

            int[] left = new int[mid1];
            int[] middle = new int[mid2 - mid1];
            int[] right = new int[length - mid2];

            System.arraycopy(array, 0, left, 0, mid1);
            System.arraycopy(array, mid1, middle, 0, mid2 - mid1);
            System.arraycopy(array, mid2, right, 0, length - mid2);

            left = mergeSort(left);
            middle = mergeSort(middle);
            right = mergeSort(right);

            return merge(left, middle, right);
        } else {
            return array;
        }
    }

    public static int[] merge(int[] left, int[] middle, int[] right) {
        int leftLength = left.length;
        int middleLength = middle.length;
        int rightLength = right.length;
        int[] result = new int[leftLength + middleLength + rightLength];
        int i = 0, m = 0, j = 0, k = 0;

        while (i < leftLength && m < middleLength && j < rightLength) {
            if (left[i] <= middle[m] && left[i] <= right[j]) {
                result[k++] = left[i++];
            } else if (middle[m] <= left[i] && middle[m] <= right[j]) {
                result[k++] = middle[m++];
            } else {
                result[k++] = right[j++];
            }
        }

        while (i < leftLength) {
            result[k++] = left[i++];
        }

        while (m < middleLength) {
            result[k++] = middle[m++];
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
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}


//int mid1 = length / 4;  // First midpoint
//            int mid2 = length / 2;  // Second midpoint
//            int mid3 = 3 * length / 4;  // Third midpoint







/*  package algo_pro;
import java.util.Scanner;

public class MergeSort3 {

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
        int length = array.length;
        if (length > 1) {
            int mid1 = length / 3;
            int mid2 = 2 * length / 3;

            int[] left = new int[mid1];
            int[] middle = new int[mid2 - mid1];
            int[] right = new int[length - mid2];

            System.arraycopy(array, 0, left, 0, mid1);
            System.arraycopy(array, mid1, middle, 0, mid2 - mid1);
            System.arraycopy(array, mid2, right, 0, length - mid2);

            System.out.println("\nLeft Array:");
            printArray(left);

            System.out.println("\nMiddle Array:");
            printArray(middle);

            System.out.println("\nRight Array:");
            printArray(right);

            left = mergeSort(left);
            middle = mergeSort(middle);
            right = mergeSort(right);

            return merge(left, middle, right);
        } else {
            return array;
        }
    }

    public static int[] merge(int[] left, int[] middle, int[] right) {
        int leftLength = left.length;
        int middleLength = middle.length;
        int rightLength = right.length;
        int[] result = new int[leftLength + middleLength + rightLength];
        int i = 0, m = 0, j = 0, k = 0;

        while (i < leftLength && m < middleLength && j < rightLength) {
            if (left[i] <= middle[m] && left[i] <= right[j]) {
                result[k++] = left[i++];
            } else if (middle[m] <= left[i] && middle[m] <= right[j]) {
                result[k++] = middle[m++];
            } else {
                result[k++] = right[j++];
            }
        }

        while (i < leftLength) {
            result[k++] = left[i++];
        }

        while (m < middleLength) {
            result[k++] = middle[m++];
        }

        while (j < rightLength) {
            result[k++] = right[j++];
        }

        System.out.println("\nMerged Array:");
        printArray(result);

        return result;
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