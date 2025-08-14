
package algo_pro;

import java.util.Scanner; //read input from the user
import java.util.Arrays; //array operations

//sort array of integer

public class insertionSort {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter your array length : ");
        int sizeA = s.nextInt(); //Enter the size
        int[] A = new int[sizeA]; //create the array with user size
        System.out.println("Enter your array : ");
        for (int i = 0; i < A.length; i++) {
            A[i] = s.nextInt();
        } //enter the array element
        insertionSort(A, A.length); //called insertionSort method 
        System.out.println("Sorted Array :" + Arrays.toString(A)); //print the sorted array
    }
    // sort the array, a = array of int , n = number of elements
    public static void insertionSort(int[] A, int n) {
        for (int i = 1; i < n; i++) { //start from the second element   0,1,2
            int key = A[i];
            int j = i - 1; //previous element
            while (j >= 0 && A[j] > key) { // 0 to cheak we e haven't reached the beginning of the array , A[j] to find correct position  
                A[j + 1] = A[j]; //shift to the right and create space for key value
                j = j - 1; //move previous element
            }
           A[j + 1] = key; //insert the key value in the correct position
       }
   }
}

