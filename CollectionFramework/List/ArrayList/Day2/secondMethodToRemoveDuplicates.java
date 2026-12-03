package CollectionFramework.List.ArrayList.Day2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class secondMethodToRemoveDuplicates {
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

        HashSet<Integer> set = new HashSet<>(list);
        ArrayList<Integer> updatedList = new ArrayList<>(set);
        System.out.println("Updated list : " + updatedList);

    }
}
