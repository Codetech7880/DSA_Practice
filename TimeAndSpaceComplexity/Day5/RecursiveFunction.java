package TimeAndSpaceComplexity.Day5;

import java.util.Scanner;

public class RecursiveFunction { 

    static void fun(int n) {

        if (n <= 1) {
            return;
        }

        System.out.println("n = " + n);

        fun(n - 1);
        fun(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        fun(n);

        sc.close();

        // Time Complexity  --> O(2^n)
        // Space Complexity --> O(n)
    }
}
