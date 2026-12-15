package ArraysProblems.Day6;

import java.util.Scanner;

public class TwoSumArray {
    public boolean findTwoElementSum(int[] arr, int target){
        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){
                if((arr[i] + arr[j]) == target){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.print("Enter target sum value : ");
        int target = sc.nextInt();

        for(int i = 0; i < size; i++){
            System.out.print("Enter value : ");
            arr[i] = sc.nextInt();
        }

        TwoSumArray obj = new TwoSumArray();
        boolean targetSum = obj.findTwoElementSum(arr, target);
        System.out.println("Target sum exists : " + targetSum);

        sc.close();
    }
}
