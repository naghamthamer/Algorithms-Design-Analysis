
package algo_pro;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class fibb {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of Fibonacci sequence elements: ");
        int n = scanner.nextInt();

        List mylist = new ArrayList();
        mylist.add(0);
        mylist.add(1);
        mylist.add(1);

        int i = 3;

        while (i <= n) {
            int t1 = (int) mylist.get(i - 1);
            int t2 = (int) mylist.get(i - 2);
            int t3 = t1 + t2;
            mylist.add(t3);
            i = i + 1;
        }

        // Print the Fibonacci sequence
        System.out.println("Fibonacci sequence:");
        for (int j = 0; j < n; j++) {
            System.out.print(mylist.get(j) + " ");
        }

        // Optionally, you can print the nth element
        System.out.println("\nValue of the " + n + "th element: " + mylist.get(n - 1));
    }
}


//public class fibb {

//  private static long[] fibsum; // Array
  
//  public static void main(String[] args) {
  
//  int n = 50;
  
//  fibsum = new long[n + 1]; // 0 1 2 3 4 ...

  
//  System.out.println(fib(n));
  
//  }
  
//  private static long fib(int n) {
//  if (n <= 1) { // 0 1 base case
//  return n;
  
//  }
  
//  if (fibsum[n] != 0) {
//  return fibsum[n];
  
//  }
  
//  long nthfib = (fib(n - 1) + fib(n - 2));
//  fibsum[n] = nthfib;
  
//  return nthfib;
// }
  
//  }
  
  
  // O(n)

