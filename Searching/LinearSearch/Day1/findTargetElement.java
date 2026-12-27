package Searching.LinearSearch.Day1;

import java.util.Scanner;

public class findTargetElement {
    
    public int returnIndexOfTargetElemeny(int[] nums, int target){
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == target){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter value : ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target element : ");
        int target = sc.nextInt();

        findTargetElement obj = new findTargetElement();
        int index = obj.returnIndexOfTargetElemeny(arr, target);
        System.out.println("Target element index are : " + index);

        sc.close();
    }

}
