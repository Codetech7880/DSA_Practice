package CollectionFramework.Queue.LinkedList;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class frontAndRearOperations {
    public static void main(String[] args) {
        
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the size of the queue : ");
        int size = sc.nextInt();

        Deque<Integer> queue = new LinkedList<>();

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            int value = sc.nextInt();

            queue.offer(value);
        }

        System.out.println("Original queue is : " + queue);
        System.out.println("Front element is : " + queue.peek());
        System.out.println("Rear element is : " + queue.peekLast());

        for(int i = 0; i < 3; i++){
            int firstElement = queue.remove();
            System.out.println("first element removed : " + firstElement);
        }

        System.out.println("Remaining queue is : " + queue);

        sc.close();

    }
}
