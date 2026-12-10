package CodingSession.Day5.List;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindDuplicatesFromList {


    public static void findDuplicateElementsFromArray(List<Integer> intList){
        Set<Integer> set = new HashSet<>();
        List<Integer> duplicates = intList.stream()
                .filter(element -> !set.add(element))       // filters element which are not accepted by Set collection, because they are duplicates and Set doesn't allow duplicate elements
                .toList();
        System.out.println("Duplicate elements from list:");
        duplicates.forEach(System.out::println);
    }


    public static void main(String[] args) {
        List<Integer> numList = Arrays.asList(10,20,30,10,90,50,30,40,90);
        findDuplicateElementsFromArray(numList);
    }
}
