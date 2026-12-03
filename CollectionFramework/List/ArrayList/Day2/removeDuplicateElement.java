package CollectionFramework.List.ArrayList.Day2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class removeDuplicateElement {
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
        System.out.println("Original list : " + list);

        ArrayList<Integer> newList = new ArrayList<>();
        Iterator<Integer> itr = list.iterator();
        while(itr.hasNext()){
            int value = itr.next();
            if(!newList.contains(value)){
                newList.add(value);
            }
        }
        System.out.println(newList);

        sc.close();

    }
}
