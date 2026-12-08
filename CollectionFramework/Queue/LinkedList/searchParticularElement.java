package CollectionFramework.Queue.LinkedList;

import java.util.LinkedList;
import java.util.Scanner;

public class searchParticularElement {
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
        System.out.print("Which index are you want to get : ");
        int indexValue = sc.nextInt();
        System.out.println("Searching at a particular index : " + list.get(indexValue));

        sc.close();

    }
}
