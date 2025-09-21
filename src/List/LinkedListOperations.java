package List;

import java.util.LinkedList;

public class LinkedListOperations {
    public static void main(String[] args) {

        LinkedList<String> linkedList = new LinkedList<>();

        linkedList.add("Mango");
        linkedList.add("Banana");
        linkedList.add("Fish");
        linkedList.add("Cherry");
        linkedList.add("Apple");
        linkedList.add("");             // allow multiple null values
        linkedList.add("");             // allow multiple null values
        linkedList.add("Apple");

        linkedList.addFirst("Guava");
        System.out.println("First Element : "+linkedList.getFirst());           // return first element
        System.out.println("Last Element : "+linkedList.getLast());             // return last element
        System.out.println(linkedList.get(3));
        //System.out.println(linkedList.set(3,"Pineapple"));
        System.out.println("Removed Element : "+linkedList.removeFirst());      // return removed element
        System.out.println(linkedList);
        System.out.println("Removed Element : "+linkedList.removeLast());       // return removed element
        System.out.println(linkedList);

        /*for (String fruits : linkedList){
            System.out.println(fruits);
        }*/
    }
}
