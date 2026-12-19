package Sorting.SelectionSort.Day1;

import java.util.Arrays;
import java.util.Scanner;

public class minAndMaxElement {
    public int[] findingMinAndMax(int[] arr){
        for(int i = 0; i < arr.length-1; i++){
            int minIndex = i;
            for(int j = i+1; j < arr.length; j++){
                if(arr[minIndex] > arr[j]){
                    minIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
        return arr;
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

        System.out.println("Before sorting : " + Arrays.toString(arr));

        minAndMaxElement obj = new minAndMaxElement();
        int[] result = obj.findingMinAndMax(arr);
        System.out.println("Sorted array is : " + Arrays.toString(result));
        System.out.println("Min element is : " + result[0]);
        System.out.println("Max element is : " + result[result.length-1]);

        sc.close();

    }
}
