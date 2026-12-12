import java.util.Arrays;
import java.util.Scanner;

public class alternateExtremeElement {
    public int[] updatedList(int[] arr){
        Arrays.sort(arr);
        
        int[] newArr = new int[arr.length];

        int left = 0;
        int right = arr.length - 1;

        for(int i = 0; i < arr.length; i++){
            if(i % 2 != 0){
                newArr[i] = arr[left];
                left++;
            }else{
                newArr[i] = arr[right];
                right--;
            }
        }
        System.out.println("Sorted array : " + Arrays.toString(arr));
        return newArr;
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

        alternateExtremeElement obj = new alternateExtremeElement();
        int[] result = obj.updatedList(arr);
        System.out.println("Updated element is : " + Arrays.toString(result));
    }
}
