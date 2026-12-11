import java.util.Scanner;

public class countZerosAndOnes {

    public int[] countSum(int[] arr){
        int onesCount = 0;
        int zerosCount = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 1){
                onesCount += 1;
            }else{
                zerosCount += 1;
            }
        }
        int[] updatedArray = {onesCount, zerosCount};
        return updatedArray;

    }
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of an array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            System.out.print("Enter values : ");
            arr[i] = sc.nextInt();
        }

        countZerosAndOnes obj = new countZerosAndOnes();
        int[] result = obj.countSum(arr);
        System.out.println("Ones sum is : " + result[0]);
        System.out.println("Zeros sum is : " + result[1]);

        sc.close();

    }
}
