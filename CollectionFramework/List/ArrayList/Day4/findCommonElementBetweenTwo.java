package CollectionFramework.List.ArrayList.Day4;

import java.util.ArrayList;
import java.util.Scanner;

public class findCommonElementBetweenTwo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of first arrayList : ");
        int n1 = sc.nextInt();
        
        ArrayList<Integer> list1 = new ArrayList<>();
        
        for(int i = 0; i < n1; i++){
            System.out.print("Enter values of first arrayList : ");
            int value1 = sc.nextInt();
            
            list1.add(value1);
        }
        System.out.println("This is our first arrayList : " + list1);

        System.out.print("Enter size of second arrayList : ");
        int n2 = sc.nextInt();

        ArrayList<Integer> list2 = new ArrayList<>();

        for(int i = 0; i < n2; i++){
            System.out.print("Enter values of second arrayList : ");
            int value2 = sc.nextInt();

            list2.add(value2);
        }
        System.out.println("This is our second arrayList : " + list2);

        for(int i = 0; i < n1; i++){
            for(int j = 0; j < n2; j++){
                if(list1.get(i) == list2.get(j)){
                    System.out.println("Common element are : " + list1.get(i));
                }
            }
        }

    }
}
