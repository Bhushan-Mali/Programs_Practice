package Stream.List;

import java.util.*;

public class ReverseElements {

    public static void main(String[] args) {

//        int[] numbers = {10,20,5,45,30,40,50};
//
//        Object[] reversedArray = Arrays.stream(numbers).boxed().sorted(Comparator.reverseOrder()).toArray();
//        System.out.println(Arrays.toString(reversedArray));

        List<String> cousins = new ArrayList<String>();
        cousins.add("Ganesh");
        cousins.add("Varsha");
        cousins.add("Aakash");
        cousins.add("Bhushan");
        cousins.add("Resha");

//        List<String> sortedList = cousins.stream()
//                                    .sorted(Comparator.reverseOrder())
//                                    .toList();
//
//        for(String names : sortedList){
//            System.out.println(names);
//        }

        for(int i=cousins.size()-1; i>=0; i--) {
            System.out.println(cousins.get(i));
        }
    }
}
