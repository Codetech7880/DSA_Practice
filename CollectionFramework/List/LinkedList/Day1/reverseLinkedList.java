package CollectionFramework.List.LinkedList.Day1;

import java.util.Collections;
import java.util.LinkedList;

public class reverseLinkedList {
    public static void main(String[] args) {
        
        // Creating an linkedList object.
        LinkedList<Integer> arr = new LinkedList<>();

        // Adding element in the linked list.
        arr.add(101);
        arr.add(102);
        arr.add(103);
        arr.add(104);
        arr.add(105);

        // Printing the whole linked list in the form of array.
        System.out.println(arr);

        // Reverse the array and print it.
        Collections.reverse(arr);
        System.out.println(arr);


    }
}
