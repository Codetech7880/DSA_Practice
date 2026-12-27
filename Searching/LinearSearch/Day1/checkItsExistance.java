package Searching.LinearSearch.Day1;

import java.util.Scanner;

public class checkItsExistance {
    
    public String elementExistance(int[] nums, int target){

    for(int i = 0; i < nums.length; i++){
            if(nums[i] == target){
                return "Element exist";
            }
        }
        return "Element not exist";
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

        checkItsExistance obj = new checkItsExistance();
        String isExist = obj.elementExistance(arr, target);
        System.out.println("Target element index are : " + isExist);

        sc.close();
    }

}
