package ArraysProblems.Day6;

import java.util.Scanner;

public class removeDublicateElement {

    public int removeDublicates(int[] arr){
        int i = 0;
        int j = 1;
        int n = arr.length;
        while(j < n){
            if(arr[i] == arr[j]){
                j++;
            }else{
                // not equal case
                i++;
                arr[i] = arr[j];
                j++;
            }
        }
        return  i+1;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter value : ");
            arr[i] = sc.nextInt();
        }

        removeDublicateElement obj = new removeDublicateElement();
        int result = obj.removeDublicates(arr);
        System.out.println("unique elements : " + result);

        sc.close();
    }
}
