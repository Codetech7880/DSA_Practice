package CollectionFramework.List.ArrayList.Day3;

import java.util.ArrayList;
import java.util.Scanner;

public class swapTwoElements {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vlues : ");
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            System.out.print("Enter the value : ");
            int value = sc.nextInt();

            list.add(value);
        }
        System.out.println("Original list is : " + list);

        int temp = list.get(1);
        list.set(1, list.get(3));
        list.set(3, temp);

        System.out.println("Swapped list is : " + list);

        sc.close();
    }
}
