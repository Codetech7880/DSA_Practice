import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class rotateArrayDequeue {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the queue : ");
        int size = sc.nextInt();

        // Use Deque instead of Queue to access both ends
        Deque<Integer> queue = new ArrayDeque<>();
        int k = 2;

        for (int i = 0; i < size; i++) {
            System.out.print("Enter the value : ");
            int value = sc.nextInt();

            queue.offer(value); // Adds to the tail (end)
        }
        
        System.out.println("Before rotating : " + queue);

        // Rotate right by k positions
        if (!queue.isEmpty()) {
            int rotations = ((k % queue.size()) + queue.size()) % queue.size();
            for (int i = 0; i < rotations; i++) {
                queue.offerFirst(queue.pollLast());
            }
        }

        System.out.println("After rotating : " + queue);
        sc.close();
    }
}
