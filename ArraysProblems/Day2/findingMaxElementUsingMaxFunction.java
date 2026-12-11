// package ArraysProblems.Day2;

import java.lang.Math;
import java.util.Arrays;
import java.util.Scanner;

public class findingMaxElementUsingMaxFunction {

    public int maxElement(int[] arr){
        int max = arr[0];
        for(int i = 0; i < arr.length; i++){
            max = Math.max(arr[i], max);
        }

        return max;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter values : ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Entire array is : " +Arrays.toString(arr));
        findingMaxElementUsingMaxFunction obj = new findingMaxElementUsingMaxFunction();
        int result = obj.maxElement(arr);
        System.out.println("Max element : " + result);

    }
}
