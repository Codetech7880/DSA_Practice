package CollectionFramework.List.ArrayList.Day3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class sortInDescending {
    public static void main(String[] args) {
        
        Scanner sc =  new Scanner(System.in);

        System.out.print("Enter the number of elements : ");
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            System.out.print("Enter the value : ");
            int value = sc.nextInt();

            list.add(value);
        }
        System.out.println("Before sorting : " + list);
        Collections.sort(list);

        ArrayList<Integer> sortedList = new ArrayList<>();
        for(int i = 0; i < n; i++){
            sortedList.add(list.getLast());
            list.removeLast();
        }
        System.out.println("Sorting in descending order : " + sortedList);

    }
}
