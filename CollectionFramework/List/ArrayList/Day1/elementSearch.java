package CollectionFramework.List.ArrayList.Day1;

import java.util.ArrayList;

public class elementSearch {
    public static void main(String[] args) {
        
        ArrayList<Integer> list = new ArrayList<>();

        list.add(200);
        list.add(800);
        list.add(300);
        list.add(700);
        list.add(400);

        System.out.println("Entire list : " + list);
        System.out.println("Checking the given element is exist or not : " + list.contains(800));

    }
}
