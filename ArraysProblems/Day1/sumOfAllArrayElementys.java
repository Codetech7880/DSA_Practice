// package ArraysProblems.Day1;

import java.util.Scanner;

public class sumOfAllArrayElementys {

    public double elementsSum(double[] arr){
        double sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum = sum + arr[i];
        }
        return sum;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int size = sc.nextInt();

        double[] arr = new double[size];
        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            arr[i] = sc.nextInt();
        }
        
        sumOfAllArrayElementys sum = new sumOfAllArrayElementys();
        double result = sum.elementsSum(arr);
        System.out.println("Total sum is : " + result);

        sc.close();

    }
}
