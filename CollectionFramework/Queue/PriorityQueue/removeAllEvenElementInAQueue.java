package CollectionFramework.Queue.PriorityQueue;

import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

public class removeAllEvenElementInAQueue {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the queue : ");
        int size = sc.nextInt();

        Queue<Integer> queue = new PriorityQueue<>();

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            int value = sc.nextInt();

            queue.offer(value);
        }
        System.out.println("Entire queue is : " + queue);

        queue.removeIf(n -> n % 2 == 0);
        System.out.println("Except even element : " + queue);

        sc.close();

    }
}
