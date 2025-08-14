
package algo_pro;

import java.math.BigInteger;
import java.util.Scanner;


public class fact {

    // Recursive method to calculate factorial
    public static BigInteger fact(int n) {
        if (n == 1) {
            return BigInteger.ONE;
        } else {
            return BigInteger.valueOf(n).multiply(fact(n - 1));
        }
    }

    public static void main(String[] args) {
        Scanner s1 = new Scanner(System.in);
        System.out.print("Enter a integer number to calculate its factorial: ");
        int num = s1.nextInt();
        
        BigInteger result = fact(num);

        System.out.println("Factorial of " + num + " is: " + result);
    }
}

//import java.util.ArrayList;
//import java.util.List;
//import java.util.Scanner;

//public class fact {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter the number of elements: ");/
//        int n = scanner.nextInt();

//        List mylist = new ArrayList();
//        mylist.add(1);
//        mylist.add(2);
//        mylist.add(6);

//        int i = 3;

//        while (i <= n) {
//            int t = (int) mylist.get(i - 1);
//            mylist.add((i - 1) * t);
//            i = i + 1;
//        }

        // Print the list
//        System.out.println("Generated list: " + mylist);
//    }
//}
