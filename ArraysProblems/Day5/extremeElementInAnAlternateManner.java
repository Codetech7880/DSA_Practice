package ArraysProblems.Day5;

import java.util.Arrays;
import java.util.Scanner;

public class extremeElementInAnAlternateManner {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Original array is : " + Arrays.toString(arr));

        int i = 0; 
        int n = size-1;
        while(i <= n){
            if(i == n){
                System.out.println(arr[i]);
                break;
            }else{
                System.out.println(arr[i]);
                i++;
                System.out.println(arr[n]);
                n--;
            }

        }

        arr.clone();

    }
}
