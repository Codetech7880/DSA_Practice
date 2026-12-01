package CollectionFramework.List.LinkedList.Day2;

import java.util.Iterator;
import java.util.LinkedList;

public class removeDuplicatesFromUnsortedLinkedList {
    public static void main(String[] args) {
        
        LinkedList<Integer> list = new LinkedList<>();
        
        list.add(20);
        list.add(10);
        list.add(70);
        list.add(70);
        list.add(30);
        list.add(90);

        Iterator<Integer> itr = list.iterator();

        Integer previous = null;
        while(itr.hasNext()){
            Integer current = itr.next();

            if(previous != null && previous.equals(current)){
                itr.remove();
            }else{
                previous = current;
            }
        }
        System.out.println(list);

    }
}
