package CollectionFramework.Queue.PriorityQueue;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

public class storeElementInDescendingOrder {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the queue : ");
        int size = sc.nextInt();

        PriorityQueue<Integer> queue1 = new PriorityQueue<>();
        Queue<Integer> queue2 = new PriorityQueue<>(Collections.reverseOrder());

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            int value = sc.nextInt();

            queue1.offer(value);
        }

        for(int i = 0; i < size; i++){
            queue2.offer(queue1.poll());
        }

        while(!queue2.isEmpty()){
            System.out.println(queue2.poll() + " ");
        }

        sc.close();

    }
}
