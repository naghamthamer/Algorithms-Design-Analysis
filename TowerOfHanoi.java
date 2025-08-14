
package algo_pro;

import java.util.Scanner;

public class TowerOfHanoi {
    private static int steps = 0;
    
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number of disks: ");
        int n = s.nextInt();
        move(n, 'A', 'B', 'C');
        System.out.println("Total moves: " + steps);
    }
    
    public static void move(int n, char source, char auxiliary, char destination) {
        if (n == 0) {
            return;
        } else {
            // Move n-1 disks from source to auxiliary peg
            move(n - 1, source, destination, auxiliary);
            
            // Move the nth disk from source to destination peg
            System.out.println("Move disk from " + source + " to " + destination);
            steps++;
            
            // Move the n-1 disks from auxiliary to destination peg
            move(n - 1, auxiliary, source, destination);
            steps++;
        }
    }
}

