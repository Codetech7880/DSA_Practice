package CollectionFramework.Queue.LinkedList;

import java.util.LinkedList;
import java.util.Scanner;

public class countEvenAndOddNumbers {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of linkedList : ");
        int size = sc.nextInt();

        LinkedList<Integer> list = new LinkedList<>();

        for(int i = 0; i < size; i++){
            System.out.print("Enter the value : ");
            int value = sc.nextInt();

            list.offer(value);
        }
        System.out.println("Original list is : " + list);

        int evenCount = 0; 
        int oddCount = 0;
        for(int i = 0; i < size; i++){
            if(list.get(i) % 2 == 0){
                evenCount++;
            }else{
                oddCount++;
            }
        }
        System.out.println("Total even elements in the list is : " + evenCount);
        System.out.println("Total odd elements in the list is : " + oddCount);

    }
}
