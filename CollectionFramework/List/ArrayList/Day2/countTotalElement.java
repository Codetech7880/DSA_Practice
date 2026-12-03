package CollectionFramework.List.ArrayList.Day2;

import java.util.ArrayList;

public class countTotalElement {
    public static void main(String[] args) {
        
        ArrayList<Integer> list = new ArrayList<>();

        list.add(101);
        list.add(108);
        list.add(107);
        list.add(106);
        list.add(105);
        list.add(104);
        list.add(103);
        list.add(102);

        System.out.println("Entire list : " + list);
        System.out.println("Total element in the given list : " + (list.size() - 1));

    }
}
