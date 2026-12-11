import java.util.Arrays;
import java.util.Scanner;

public class returnNegativeAndPositiveNumber {

    public int[] sumOfNegativeAndPositive(int[] arr){
        int positiveSum = 0;
        int negativeSum = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] < 0){
                negativeSum += arr[i];
            }else{
                positiveSum += arr[i];
            }
        }
        int[] result = {positiveSum, negativeSum};
        return result;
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

        returnNegativeAndPositiveNumber obj = new returnNegativeAndPositiveNumber();
        int[] result = obj.sumOfNegativeAndPositive(arr);
        System.out.println("Entire array is : " + Arrays.toString(result));
        System.out.println("Positive sum : " + result[0]);
        System.out.println("Negative sum : " + result[1]);

    }
}
