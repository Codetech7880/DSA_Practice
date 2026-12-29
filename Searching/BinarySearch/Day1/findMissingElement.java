package Searching.BinarySearch.Day1;

import java.util.Scanner;

public class findMissingElement {
    public int missingElement(int[] nums){
        int n = nums.length;
        int start = 0;
        int end = n;
        int mid = start + (end - start) / 2;
        
        while(start <= end){
            
            if (nums[mid] == mid + 1) {
                start = mid + 1;
            } 
            else {
                end = mid - 1;
            }
            mid = start + (end - start) / 2;
        }

        return start + 1;
    }
    public static void main(String[] args) {
        
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the size of aan array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            arr[i] = sc.nextInt();
        }

        findMissingElement obj = new findMissingElement();
        int result = obj.missingElement(arr);
        System.out.println("The missing element is : " + result);
        
        sc.close();

    }
}
