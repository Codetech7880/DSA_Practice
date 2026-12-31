package Maths.level5;

import java.util.Scanner;

public class powerOfFour {
    public boolean isPowerOfFour(int n) {
        if(n <= 0){
            return false;
        }
        for(int i = 0; i <= 30; i++){
            if(Math.pow(4, i) == n){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();

        powerOfFour obj = new powerOfFour();
        boolean result = obj.isPowerOfFour(num);
        System.out.println("Given number is power of four : " + result);

        sc.close();

    }
}