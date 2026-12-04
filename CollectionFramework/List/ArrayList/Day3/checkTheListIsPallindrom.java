package CollectionFramework.List.ArrayList.Day3;

import java.util.ArrayList;
import java.util.Scanner;

public class checkTheListIsPallindrom {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of list elements : ");
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            System.out.print("Enter numbers : ");
            int value = sc.nextInt();

            list.add(value);
        }
        System.out.println("Original list : " + list);

        boolean isPallindrom = true;

        for(int i = 0; i < list.size() / 2; i++ ){
            if(!list.get(i).equals(list.get(list.size()-1-i))){
                isPallindrom = false;
                return ;
            }
        }
        if(isPallindrom){
            System.out.println("ArrayList is Pallindrom.");
        }else{
            System.out.println("ArrayList is not pallindrom.");
        }

        sc.close();

    }
}
