package CollectionFramework.List.LinkedList.Day2;

import java.util.Iterator;
import java.util.LinkedList;

public class sumOfAllNodes {
    public static void main(String[] args) {
        
        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        // Creating an iterator object.
        Iterator<Integer> itr = list.iterator();
        
        // Initializing a temporary object as zero.
        Integer sum = 0;

        while(itr.hasNext()){
            // Finding the sum of the given list in a linkedList.
            sum += itr.next();
        }
        // Printing the sum of all element in a linkedList.
        System.out.println(sum);

    }
}
