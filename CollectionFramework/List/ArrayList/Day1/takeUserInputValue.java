package CollectionFramework.List.ArrayList.Day1;

import java.util.ArrayList;
import java.util.Scanner;

public class takeUserInputValue {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of values : ");
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            System.out.print("Enter value : ");
            int value = sc.nextInt();

            list.add(value);
        }   

        System.out.println("Printing entire list : " + list);

        sc.close();

    }
}
