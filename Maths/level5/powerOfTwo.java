package Maths.level5;

import java.util.Scanner;

public class powerOfTwo {
   public boolean isPowerOfTwo(int n) {
        if(n <= 0){
            return false;
        }
        for(int i = 0; i <= 30; i++){
            if(Math.pow(2, i) == n){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();

        powerOfTwo obj = new powerOfTwo();
        boolean result = obj.isPowerOfTwo(num);
        System.out.println("Given number is power of two : " + result);

        sc.close();

    }
}