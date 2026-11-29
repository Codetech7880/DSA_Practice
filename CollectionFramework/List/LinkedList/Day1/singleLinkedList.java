package CollectionFramework.List.LinkedList.Day1;

import java.util.LinkedList;

class singleLinkedList{
    public static void main(String[] args) {
        
        LinkedList<Integer> arr1 = new LinkedList<>();

        // add() method.
        // remove() method.
        arr1.add(100);
        arr1.add(101);
        arr1.add(102);
        System.out.println(arr1);
        System.out.println(arr1.remove(0));

        LinkedList<Integer> arr2 = new LinkedList<>();

        // addAll() method.
        // removeAll() method.
        arr2.addAll(arr1);
        arr2.add(201);
        arr2.add(202);
        System.out.println(arr2);
        arr2.removeAll(arr1);
        System.out.println(arr2);

        // remove() method.
        System.out.println(arr2.remove());

        // size() method.
        System.out.println(arr2.size());

    }
}