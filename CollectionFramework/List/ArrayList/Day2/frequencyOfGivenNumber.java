package CollectionFramework.List.ArrayList.Day2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class frequencyOfGivenNumber {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of values : ");
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            System.out.print("Enter value : ");
            int value = sc.nextInt();

            list.add(value);
        }
        System.out.println("Original list : " + list);
        System.out.print("Which number you have to find there frequency : ");
        int userFreqCount = sc.nextInt();

        Iterator<Integer> itr = list.iterator();
        int count = 0;
        while(itr.hasNext()){
            if(list.contains(userFreqCount)){
                if(userFreqCount == itr.next()){
                    count = count + 1;
                }
            }else{
                System.out.println("Element not found!");
                return ;
            }
        }
        System.out.println("Total frequency of " + userFreqCount + " is : " + count);

        sc.close();

    }
}
