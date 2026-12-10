// package ArraysProblems.Day1;

import java.util.Arrays;
import java.util.Scanner;

public class multiplyEachElementByTen {

    public int[] multiplyOperation(int[] arr){
        for(int i = 0; i < arr.length; i++){
            arr[i] = arr[i] * 10;
        }
        return arr;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            arr[i] = sc.nextInt();
        }

        multiplyEachElementByTen obj = new multiplyEachElementByTen();
        int[] result = obj.multiplyOperation(arr);
        System.out.println("Updated list is : " + Arrays.toString(result));

        sc.close();

    }
}
