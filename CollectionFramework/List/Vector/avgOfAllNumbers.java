package CollectionFramework.List.Vector;

import java.util.Scanner;
import java.util.Vector;

public class avgOfAllNumbers {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of vector : ");
        int size = sc.nextInt();

        Vector<Integer> vector = new Vector<>();

        for(int i = 0; i < size; i++){
            System.out.print("Enter value : ");
            int value = sc.nextInt();

            vector.add(value);
        }

        int sum = 0;
        for(int i = 0; i < size; i++){
            sum = sum + vector.get(i);
        }
        int average = sum / size;
        System.out.println("Average of vector list : " + average);

        sc.close();
    }
}
