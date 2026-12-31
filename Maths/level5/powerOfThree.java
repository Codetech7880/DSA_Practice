package Maths.level5;

import java.util.Scanner;

public class powerOfThree {
   public boolean isPowerOfThree(int n) {
        if(n <= 0){
            return false;
        }
        for(int i = 0; i <= 30; i++){
            if(Math.pow(3, i) == n){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();

        powerOfThree obj = new powerOfThree();
        boolean result = obj.isPowerOfThree(num);
        System.out.println("Given number is power of three : " + result);

        sc.close();

    }
}