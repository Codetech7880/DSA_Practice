// package ArraysProblems.Day1;

import java.util.Arrays;
import java.util.Scanner;

public class searchAElement {

    public int[] elementSearch(int[] arr, int targetValue){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == targetValue){
                System.out.println("Element found : " + arr[i] );
                break;
            }else{
                System.out.println("Element not found : ");
            }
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

        System.out.print("Enter the target value : ");
        int targetVal = sc.nextInt();

        searchAElement obj = new searchAElement();
        int[] result = obj.elementSearch(arr, targetVal);
        System.out.println("Original array is : " + Arrays.toString(result));

        sc.close();
    }
}
