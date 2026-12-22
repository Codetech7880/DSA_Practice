package Sorting.InsertionSort.Day1;

import java.util.Arrays;
import java.util.Scanner;

public class descendingOrder {
    
    public int[] sortingInDescending(int[] nums){
        for(int i = 1; i < nums.length; i++){
            // curr = i;
            int prev = i-1;
            int currentValue = nums[i];

            while(prev >= 0 && currentValue > nums[prev]){
                nums[prev+1] = nums[prev];
                prev--;
            }
            nums[prev+1] = currentValue;
        }
        return nums;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Original array : " + Arrays.toString(arr));

        descendingOrder obj = new descendingOrder();
        int[] result = obj.sortingInDescending(arr);
        System.out.println("Sorted in descending order : " + Arrays.toString(result));

        sc.close();

    }

}
