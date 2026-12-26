import java.util.Arrays;

public class plusOneClassObject {

    public int[] plusOne(int[] digits) {

        for(int i = digits.length - 1; i >= 0; i--) {

            if(digits[i] < 9) {
                digits[i]++;
                return digits;
            }

            digits[i] = 0;
        }

        int[] updatedArray = new int[digits.length + 1];

        updatedArray[0] = 1;

        return updatedArray;
    }

    public static void main(String[] args) {

        int[] arr = {9,8,7,6,5,4,3,2,1,0};

        plusOneClassObject obj = new plusOneClassObject();

        int[] result = obj.plusOne(arr);

        System.out.println(Arrays.toString(result));
    }
}