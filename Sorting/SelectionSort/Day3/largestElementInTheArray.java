package Sorting.SelectionSort.Day3;

import java.util.Arrays;
import java.util.Scanner;

public class largestElementInTheArray {
    public int[] findLargestElement(int[] nums){
        for(int i = 0; i < nums.length-1; i++){
            int minIndex = i;
            for(int j = i+1; j < nums.length; j++){
                if(nums[minIndex] > nums[j]){
                    minIndex = j;
                }
            }
            int temp = nums[i];
            nums[i] = nums[minIndex];
            nums[minIndex] = temp;
        }
        return nums;

    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            arr[i] = sc.nextInt();
        }

        largestElementInTheArray obj = new largestElementInTheArray();
        int[] result = obj.findLargestElement(arr);
        System.out.println("Sorted array : " + Arrays.toString(result));
        System.out.println("Largest element is : " + result[result.length-1]);

        sc.close();

    }
}
