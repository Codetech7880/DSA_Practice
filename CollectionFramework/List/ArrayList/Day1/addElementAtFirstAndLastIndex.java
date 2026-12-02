package CollectionFramework.List.ArrayList.Day1;

import java.util.ArrayList;
import java.util.Scanner;

public class addElementAtFirstAndLastIndex {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of values : ");
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            System.out.print("Enter the value : ");
            int value = sc.nextInt();
            list.add(value);
        }
        System.out.println("Initial list : " + list);
        list.addFirst(2020);
        list.addLast(2026);
        System.out.println("Final list after adding first and last index element : " + list);

        sc.close();

    }
}
