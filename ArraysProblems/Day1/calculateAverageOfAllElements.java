// package ArraysProblems.Day1;

import java.util.Scanner;

public class calculateAverageOfAllElements {

    public double averageCalculation(int[] arr){
        double sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum = sum + arr[i];
        }
        double average = sum / arr.length;
        return average;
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

        calculateAverageOfAllElements obj = new calculateAverageOfAllElements();
        double result = obj.averageCalculation(arr);
        System.out.println("The average sum is : " + result);

        sc.close();

    }
}
