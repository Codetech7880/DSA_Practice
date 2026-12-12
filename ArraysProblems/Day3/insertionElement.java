import java.util.Arrays;
import java.util.Scanner;

public class insertionElement {

    public int[] arrayInsertion(int[] arr){
        int position = 2; 
        int element = 25;
        int[] newArr = new int[arr.length + 1];

        for(int i = 0; i < position; i++){
            if(arr[i] == position){
                break;
            }
            newArr[i] = arr[i];
        }
        newArr[position] = element;
        for(int i = position; i < arr.length; i++){
            newArr[i+1] = arr[i];
        }

        return newArr;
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

        insertionElement obj = new insertionElement();
        int[] result = obj.arrayInsertion(arr);
        System.out.println("Updated array is : " + Arrays.toString(result));

    }
}
