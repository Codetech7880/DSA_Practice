package CollectionFramework.Queue.PriorityQueue;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;

public class findMaximumElementInTheQueue {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the queue : ");
        int size = sc.nextInt();

        PriorityQueue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            int value = sc.nextInt();

            queue.offer(value);
        }
        System.out.println("Entire queue is : " + queue);
        System.out.println("Greatest element in the queue is : " + queue.peek());

        sc.close();

    }
}
