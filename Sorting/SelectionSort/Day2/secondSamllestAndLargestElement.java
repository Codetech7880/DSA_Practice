package Sorting.SelectionSort.Day2;

import java.util.Arrays;
import java.util.Scanner;

public class secondSamllestAndLargestElement {
    public int[] sortArray(int[] nums){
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

        secondSamllestAndLargestElement obj = new secondSamllestAndLargestElement();
        int[] result = obj.sortArray(arr);
        System.out.println("Sorted array : " + Arrays.toString(result));
        System.out.println("Second smallest element is : " + result[1]);
        System.out.println("Second largest element is : " + result[result.length-2]);

        sc.close();

    }
}
