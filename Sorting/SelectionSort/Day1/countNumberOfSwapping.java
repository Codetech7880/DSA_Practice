package Sorting.SelectionSort.Day1;

import java.util.Arrays;
import java.util.Scanner;

public class countNumberOfSwapping {
    public int calculateSwapping(int[] arr){
        int count = 0;
        for(int i = 0; i < arr.length-1; i++){
            int minIndex = i;
            for(int j = i+1; j < arr.length; j++){
                if(arr[minIndex] > arr[j]){
                    minIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;

            count += 1;
        }
        return count;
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

        System.out.println("Before sorting : " + Arrays.toString(arr));

        countNumberOfSwapping obj = new countNumberOfSwapping();
        int result = obj.calculateSwapping(arr);
        System.out.println("Number of swapping : " + result);

        sc.close();

    }
}
