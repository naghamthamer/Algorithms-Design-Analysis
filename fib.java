
package algo_pro;

import java.util.Scanner;

public class fib {

    // Recursive method to calculate factorial
    public static int fib(int n) {
        if (n == 1 || n == 2) {
            return 1;
        } else {
            return fib(n - 1) + fib(n - 2);
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter an integer to calculate its Fibonacci sequence: ");
        int num = s.nextInt();
        
        int result = fib(num);

        System.out.println("Fibonacci sequence of " + num + " is: " + result);
    }
}







/* import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

class TreeNode {
    int value;
    TreeNode left, right;

    public TreeNode(int value) {
        this.value = value;
        this.left = this.right = null;
    }
}

public class fibTree {
    // Global list to store the last output in array
    static List<Integer> lastOutputList = new ArrayList<Integer>();

    public static TreeNode fibonacciTree(int n) {
        if (n <= 0) {
            return null;
        }
        TreeNode root = new TreeNode(n);
        root.left = fibonacciTree(n - 1);
        root.right = fibonacciTree(n - 2);
        return root;
    }

    public static void printTree(TreeNode node, int level, String prefix) {
        if (node != null) {
            for (int i = 0; i < level * 4; i++) {
                System.out.print(" ");
            }
            System.out.println(prefix + "fib(" + node.value + ") = " + fibonacci(node.value));

            // Store the last output in the global list
            lastOutputList.add(fibonacci(node.value));

            if (node.left != null || node.right != null) {
                printTree(node.left, level + 1, "L--- ");
                printTree(node.right, level + 1, "R--- ");
            }
        }
    }

    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int n = scanner.nextInt();

        // Create and print the Fibonacci tree for the entered value of n
        TreeNode fibonacciTreeRoot = fibonacciTree(n);
        printTree(fibonacciTreeRoot, 0, "Root: ");

        // Print the last output as an array
        System.out.println("\nLast Output in Array: " + lastOutputList);
    }
}*/