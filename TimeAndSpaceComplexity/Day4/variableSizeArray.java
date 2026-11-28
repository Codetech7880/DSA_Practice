package TimeAndSpaceComplexity.Day4;

import java.util.Scanner;

public class variableSizeArray {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        for(int i = 0; i < n; i++){
            System.out.print("Enter the value of index " + i + " : ");
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i < n; i++){
            System.out.println("Value at index " + i + " is : " + arr[i]);
        }

        sc.close();

        // Time complexity --> O(n)
        // Space complexity --> O(n)

    }
}
