package Searching.LinearSearch.Day2;

import java.util.Scanner;

public class countOccurence {
    public int claculateOccurance(int[] nums, int target){
        int count = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == target){
                count++;
            }
        }
        return count;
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

        countOccurence obj = new countOccurence();
        int total = obj.claculateOccurance(arr, target);
        System.out.println("Total occurance of target element is : " + total);

        sc.close();

    }
}
