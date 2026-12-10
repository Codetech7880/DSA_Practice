// package ArraysProblems.Day1;

import java.util.Arrays;
import java.util.Scanner;

public class findMaxElement {

    public int maxElement(int[] arr){
        Arrays.sort(arr);
        return arr[arr.length - 1];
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
        
        findMaxElement obj = new findMaxElement();
        int largestElement = obj.maxElement(arr);
        System.out.println("Array is : " + Arrays.toString(arr));
        System.out.println("Largest element is : " + largestElement);
    }
}
