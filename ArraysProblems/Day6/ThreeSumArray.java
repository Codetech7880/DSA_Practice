package ArraysProblems.Day6;

import java.util.Arrays;
import java.util.Scanner;

public class ThreeSumArray {

    public boolean findThreeSumArray(int[] arr, int target) {

        Arrays.sort(arr);

        for (int i = 0; i < arr.length - 2; i++) {

            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {

                int sum = arr[i] + arr[left] + arr[right];

                if (sum == target) {
                    return true;
                }
                else if (sum < target) {
                    left++;
                }
                else {
                    right--;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter array elements: ");
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target value: ");
        int target = sc.nextInt();

        ThreeSumArray obj = new ThreeSumArray();

        boolean result = obj.findThreeSumArray(arr, target);

        System.out.println("Is target found: " + result);

        sc.close();
    }
}