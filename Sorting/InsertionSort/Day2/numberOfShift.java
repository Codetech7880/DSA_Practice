package Sorting.InsertionSort.Day2;

import java.util.Scanner;

class numberOfShift {
    public int findNumberOfShift(int[] nums){
        int count  = 0;
        for(int i = 1; i < nums.length; i++){
            int prev = i-1;
            int currentValue = nums[i];

            while(prev >= 0 && currentValue < nums[prev]){
                nums[prev+1] = nums[prev];
                count++;
                prev--;
            }
            nums[prev+1] = currentValue;
        }
        return  count;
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

        numberOfShift obj = new numberOfShift();
        int result = obj.findNumberOfShift(arr);
        System.out.println("Total number of shift : " + result);

        sc.close();

    }
}
