package Sorting.BubbleSort.Day2;

import java.util.Arrays;
import java.util.Scanner;

public class printTheArrayAfterEveryPass {
    public int[] printeverypass(int[] arr){
        for(int i = 0; i < arr.length-1; i++){
            for(int j = 0; j < arr.length-i-1; j++){
                if(arr[j] < arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
            System.out.println("Pass number "+ i +" : " + Arrays.toString(arr));
        }
        return arr;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array : ");
        int size = sc.nextInt();

        int [] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter values : ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Original array is : " + Arrays.toString(arr));

        printTheArrayAfterEveryPass obj = new printTheArrayAfterEveryPass();
        int [] result = obj.printeverypass(arr);
        System.out.println("Sorted array is : " + Arrays.toString(result));

        sc.close();

    }
}
