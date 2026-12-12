// package ArraysProblems.Day3;

import java.util.Arrays;
import java.util.Scanner;

public class swapAlternateEElement {
    public int[] alternateSwaping(int[] arr){
        for(int i = 0; i < arr.length-1; i++){  
            int temp = arr[i];
            arr[i] = arr[i + 1];
            arr[i + 1] = temp;
        }
        return arr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            arr[i] = sc.nextInt();
        }

        swapAlternateEElement obj = new swapAlternateEElement();
        int[] result = obj.alternateSwaping(arr);
        System.out.println("Entire array is : " + Arrays.toString(result));
    }
}
