package Sorting.InsertionSort.Day2;

import java.util.Arrays;
import java.util.Scanner;

public class SortOnlyEvenElement {

    public int[] evenElementSorting(int[] arr) {

        for(int i = 1; i < arr.length; i++) {

            if(arr[i] % 2 == 0) {

                int prev = i - 1;
                int currentValue = arr[i];

                while(prev >= 0 &&
                      arr[prev] % 2 == 0 &&
                      arr[prev] > currentValue) {

                    arr[prev + 1] = arr[prev];
                    prev--;
                }

                arr[prev + 1] = currentValue;
            }
        }

        return arr;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of an array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++) {
            System.out.print("Enter the value: ");
            arr[i] = sc.nextInt();
        }

        SortOnlyEvenElement obj = new SortOnlyEvenElement();

        int[] result = obj.evenElementSorting(arr);

        System.out.println("Updated Array: " +
                           Arrays.toString(result));

        sc.close();
    }
}
