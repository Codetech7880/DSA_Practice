package ArraysProblems.Day5;

import java.util.Arrays;
import java.util.Scanner;

public class elementShiftByOnePosition {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Original array is : " + Arrays.toString(arr));

        for(int i = size-1; i > 0; i--){
            int temp = arr[i];
            arr[i] = arr[i-1];
            arr[i-1] = temp;
        }

        System.out.println("Element shift by one position : " + Arrays.toString(arr));

        sc.close();

    }
}
