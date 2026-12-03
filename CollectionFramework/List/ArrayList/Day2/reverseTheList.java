package CollectionFramework.List.ArrayList.Day2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class reverseTheList {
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
        System.out.println("Original list : " + list);

        Iterator<Integer> itr = list.iterator();
        ArrayList<Integer> reverseList = new ArrayList<>();
        while(itr.hasNext()){
            reverseList.add(list.get(list.size() - 1));
            list.removeLast();
        }
        System.out.println("After reverse the list : " + reverseList);

        sc.close();

    }
}
