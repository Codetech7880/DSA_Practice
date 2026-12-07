import java.util.ArrayDeque;
import java.util.Scanner;

public class seperateEvenAndOddValue {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of dequeue : ");
        int n = sc.nextInt();

        ArrayDeque<Integer> quque = new ArrayDeque<>();

        for(int i = 0; i < n; i++){
            System.out.print("Enter value : ");
            int value = sc.nextInt();

            if(value % 2 == 0){
                quque.offerFirst(value);
            }else{
                quque.offerLast(value);
            }
        }

        System.out.println("Entire queue is : " + quque);

    }
}
