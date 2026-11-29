package CollectionFramework.List.LinkedList.Day1;

import java.util.LinkedList;

public class findMiddleElement {
    public static void main(String[] args) {
        
        LinkedList<Integer> list = new LinkedList<>();

        list.add(001);
        list.add(002);
        list.add(003);
        list.add(004);
        list.add(005);

        if(list.size() % 2 == 0){
            int firstMiddleElement = list.size() / 2;
            int secondMiddleElement = (list.size() + 2) / 2;
            System.out.println("First and second middle element is : " + firstMiddleElement + " and " + secondMiddleElement);
        }else{
            int middleElement = (list.size() + 1) / 2;
            System.out.println("Middle element is : " + middleElement);
        }
    }
}
