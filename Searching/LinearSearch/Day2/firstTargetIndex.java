package Searching.LinearSearch.Day2;

import java.util.Scanner;

public class firstTargetIndex {
    public int firstIndexOccurance(int[] nums, int target){
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == target){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array : " );
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the target element : ");
        int target = sc.nextInt();

        firstTargetIndex obj = new firstTargetIndex();
        int firstOccurance = obj.firstIndexOccurance(arr, target);
        System.out.println("First target element is : " + firstOccurance);

        sc.close();

    }
}
