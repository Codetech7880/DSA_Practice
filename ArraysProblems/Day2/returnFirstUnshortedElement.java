import java.util.Scanner;

public class returnFirstUnshortedElement {
    public int returnElement(int[] arr){
        for(int i = 0; i < arr.length; i++){
            if(arr[i + 1] <= arr[i]){
                return arr[i+1];
            }
        }
        return -1;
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

        returnFirstUnshortedElement obj = new returnFirstUnshortedElement();
        int result = obj.returnElement(arr);
        System.out.println("First unsorted element is : " + result);
    }
}
