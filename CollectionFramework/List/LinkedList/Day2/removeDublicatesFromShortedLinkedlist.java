package CollectionFramework.List.LinkedList.Day2;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

public class removeDublicatesFromShortedLinkedlist {
    public static void main(String[] args) {
        
        LinkedList<Integer> list = new LinkedList<>();
        
        list.add(10);
        list.add(11);
        list.add(12);
        list.add(12);
        list.add(14);
        list.add(15);

        Collections.sort(list);

        Iterator<Integer> itr = list.iterator();
        Integer previous = null;

        while(itr.hasNext()){
            Integer current = itr.next();

            if(previous != null && previous.equals(current)){
                itr.remove();;
            }else{
                previous = current;
            }
        }
        System.out.println(list);

    }
}
