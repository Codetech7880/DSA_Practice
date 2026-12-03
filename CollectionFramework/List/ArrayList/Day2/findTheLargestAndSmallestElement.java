package CollectionFramework.List.ArrayList.Day2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class findTheLargestAndSmallestElement {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of element : ");
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            System.out.print("Enter the value : ");
            int value = sc.nextInt();
            list.add(value);
        }
        System.out.println("Initial list : " + list);
        Collections.sort(list);
        System.out.println("Shorted list is : " + list);
        System.out.println("Smallest element is : " + list.get(0));
        System.out.println("Largest element is : " + list.get(list.size() - 1));

        sc.close();

    }
}
