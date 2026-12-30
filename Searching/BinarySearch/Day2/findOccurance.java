package Searching.BinarySearch.Day2;

import java.util.Scanner;

public class findOccurance {
    
    public int findLowerBound(int[] nums, int target){
        int n = nums.length;
        int start = 0;
        int end = n-1;
        int ans = n;
        while(start <= end){
            int mid = start + (end - start) / 2;

            if(nums[mid] >= target){
                ans = mid;
                end = mid - 1;
            }else{
                start = mid + 1;
            }
        }
        return ans;
    }
    public int findUpperBound(int[] nums, int target){
        int n = nums.length;
        int start = 0;
        int end = n-1;
        int ans = n;
        while(start <= end){
            int mid = start + (end - start) / 2;

            if(nums[mid] <= target){
                start = mid + 1;
            }else{
                ans = mid;
                end = mid - 1;
            }
        }
        return ans;
    }
    public int findOccuranceOfTargetElement(int[] arr, int target){
        findOccurance obj = new findOccurance();
        int totalOccurance = obj.findUpperBound(arr, target) - obj.findLowerBound(arr, target);
        return totalOccurance;
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int size = sc.nextInt();
        
        int [] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the target value : ");
        int target = sc.nextInt();

        findOccurance obj = new findOccurance();
        int totalOccurance = obj.findOccuranceOfTargetElement(arr, target);
        System.out.println("Total occurance : " + totalOccurance);

        sc.close();

    }

}
