package CollectionFramework.List.ArrayList.Day1;

import java.util.ArrayList;

public class removeFirstAndLastElement {
    public static void main(String[] args) {
        
        ArrayList<Integer> list = new ArrayList<>();

        list.add(20);
        list.add(30);
        list.add(80);
        list.add(60);
        list.add(40);
        list.add(10);

        System.out.println("Printing entire list : " + list);
        System.out.println("Removing first element : " + list.remove(0));
        System.out.println("Removing last element : " + list.remove(list.size() - 1));
        System.out.println("Remaining list : " + list);

    }
}
