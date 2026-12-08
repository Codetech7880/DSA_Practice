package CollectionFramework.Queue.LinkedList;

import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

public class findMaxAndMinElement {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of linkedList : ");
        int size = sc.nextInt();

        LinkedList<Integer> list = new LinkedList<>();

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            int value = sc.nextInt();

            list.offer(value);
        }
        System.out.println("Original list is : " + list);

        Collections.sort(list);
        System.out.println("Min element is : " + list.get(0));
        System.out.println("Max element is : " + list.get(size - 1));

        sc.close();

    }
}
