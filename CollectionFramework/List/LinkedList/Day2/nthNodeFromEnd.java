package CollectionFramework.List.LinkedList.Day2;

import java.util.LinkedList;

public class nthNodeFromEnd {
    public static void main(String[] args) {
        
        LinkedList<Integer> list = new LinkedList<>();

        list.add(001);
        list.add(002);
        list.add(003);
        list.add(004);
        list.add(005);

        int sizeOfTheList = list.size();
        System.out.println("The nth node form this list : " + sizeOfTheList);

    }
}
