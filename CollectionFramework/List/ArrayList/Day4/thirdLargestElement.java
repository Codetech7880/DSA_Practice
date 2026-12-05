package CollectionFramework.List.ArrayList.Day4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class thirdLargestElement {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of ArrayList : ");
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            System.out.print("Enter the values : ");
            int value = sc.nextInt();

            list.add(value);
        }
        System.out.println("ArrayList is : " + list);

        Collections.sort(list);
        System.out.println("Sorted list in ascending order is : " + list);
        System.out.println("Third largest element is : " + list.get(list.size()-3));

    }
}
