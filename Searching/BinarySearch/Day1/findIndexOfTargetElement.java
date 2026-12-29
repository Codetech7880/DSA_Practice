package Searching.BinarySearch.Day1;

import java.util.Scanner;

public class findIndexOfTargetElement {
    public int findIndex(int[] nums, int target){
        int n = nums.length;
        int start = 0;
        int end = n-1;
        int mid = (start + end) / 2;

        while(start <= end){
            if(nums[mid] == target){
                return mid;
            }else if(target > nums[mid]){
                start = nums[mid] + 1;
            }else if(target < nums[mid]){
                end = nums[mid] - 1;
            }

            mid = (start + end) / 2;
        }
        return -1;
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

        System.out.print("Enter target element : ");
        int target = sc.nextInt();

        findIndexOfTargetElement obj = new findIndexOfTargetElement();
        int index = obj.findIndex(arr, target);
        System.out.println("The index of the target element is : " + index);

        sc.close();

    }
}
