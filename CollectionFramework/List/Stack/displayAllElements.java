package CollectionFramework.List.Stack;

import java.util.Scanner;
import java.util.Stack;

public class displayAllElements {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size : ");
        int size = sc.nextInt();

        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i < size; i++){
            System.out.print("Enter the element that you want to add : ");
            int value =  sc.nextInt();

            stack.add(value);
        }

        for(int i = 0; i < size; i++){
            System.out.print("Enter the element that you want to push : ");
            int value = sc.nextInt();

            stack.push(value);
        }

        System.out.println("Entire list is : " + stack);

    }
}
