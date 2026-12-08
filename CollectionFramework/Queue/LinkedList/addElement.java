package CollectionFramework.Queue.LinkedList;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class addElement {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of a linkedList : ");
        int size = sc.nextInt();

        Queue<Integer> queue = new LinkedList<>();

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            int value = sc.nextInt();

            queue.offer(value);
        }
        System.out.println("Original list : " + queue);

        sc.close();
    }
}
