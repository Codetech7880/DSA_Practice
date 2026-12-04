package CollectionFramework.List.ArrayList.Day3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class anotherMethodToSwapAnArrayList {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of values : ");
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            System.out.print("Enter the values : ");
            int values = sc.nextInt();

            list.add(values);
        }
        System.out.println("Original list is : " + list);

        Collections.swap(list, 1, 3);
        System.out.println("Swapped element on the basis of their index : " + list);

        sc.close();

    }
}
