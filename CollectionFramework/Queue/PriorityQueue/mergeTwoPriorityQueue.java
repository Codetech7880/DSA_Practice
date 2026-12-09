package CollectionFramework.Queue.PriorityQueue;

import java.util.PriorityQueue;
import java.util.Scanner;

public class mergeTwoPriorityQueue {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of 1st queue : ");
        int size1 = sc.nextInt();
        PriorityQueue<Integer> queue1 = new PriorityQueue<>();

        for(int i = 0; i < size1; i++){
            System.out.print("Enter the value of 2st queue : ");
            int value1 = sc.nextInt();

            queue1.offer(value1);
        }

        System.out.print("Enter the size of 2nd queue : ");
        int size2 = sc.nextInt();
        PriorityQueue<Integer> queue2 = new PriorityQueue<>();

        for(int i = 0; i < size2; i++){
            System.out.print("Enter the value of 2nd queue : ");
            int value2 = sc.nextInt();

            queue2.offer(value2);
        }

        System.out.println("First queue is : " + queue1);
        System.out.println("Second queue is : " + queue2);
        
        queue1.addAll(queue2);
        System.out.println("First and Second merge together : " + queue1);

        sc.close();

    }
}
