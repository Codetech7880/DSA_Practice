package Searching.BinarySearch.Day2;

import java.util.Scanner;

public class BinarySearchProblem2 {
    public int getUpperBound(int[] nums, int target){
        int n = nums.length;
        int start = 0;
        int end = n - 1;
        int ans = n;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(nums[mid] <= target){
                // Move to right
                start = mid + 1;
            }else{
                ans = mid;

                // Move to left
                end = mid - 1;
            }
        }
        return ans;

    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : " );
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the target value : ");
        int target = sc.nextInt();

        BinarySearchProblem2 obj = new BinarySearchProblem2();
        int result = obj.getUpperBound(arr, target);
        System.out.println("Upper bound element of this target element is : " + result);

        sc.close();

    }
}
