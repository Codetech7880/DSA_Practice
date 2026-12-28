package Searching.LinearSearch.Day2;

import java.util.Scanner;

public class totalSum {
    public int SumOfElement(int[] nums){
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            sum = sum + nums[i];
        }
        return sum;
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

        totalSum obj = new totalSum();
        int total = obj.SumOfElement(arr);
        System.out.println("Total sum of target element is : " + total);

        sc.close();

    }
}
