package Sorting.BubbleSort.Day1;

import java.util.Arrays;
import java.util.Scanner;

public class sortingArrayInAsecnding {
    public int[] sortedArray(int[] arr){
        for(int i = 0; i < arr.length-1; i++){
            for(int j = 0; j < arr.length-i-1; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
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

        sortingArrayInAsecnding obj = new sortingArrayInAsecnding();
        int[] result = obj.sortedArray(arr);
        System.out.println("Sorting in ascending order is : " + Arrays.toString(result));

        sc.close();
    }
}
