package CollectionFramework.List.ArrayList.Day4;

import java.util.ArrayList;
import java.util.Scanner;

public class moveAllZerosToLast {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of values : " );
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            System.out.print("Enter the value : ");
            int value = sc.nextInt();

            list.add(value);
        }
        System.out.println("Original list is : " + list);

        int j = 0;

        for(int i = 0; i < n; i++){
           if(list.get(i) != 0){
               int temp = list.get(i);
               list.set(i, list.get(j));
               list.set(j, temp);
               j++;
           }
        }
        System.out.println("Updated list is : " + list);
        sc.close();

    }
}
