import java.util.ArrayDeque;
import java.util.Queue;

public class stackImplement {
    public static void main(String[] args) {
        
        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(101);
        queue.offer(102);
        queue.offer(103);
        queue.offer(104);

        System.out.println("Original dequeue : " + queue);
        
        System.out.println("Polled element : " + queue.poll());
        System.out.println("After polling dequeue : " + queue);
        
        System.out.println("Peek operation : " + queue.peek());
        System.out.println("Peek dequeue : " + queue);

    }
}
