package CodingSession.Day6.List;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Duplicates {


    public static void findDuplicates(List<Integer> numList){
        HashSet<Integer> set = new HashSet<>();
        List<Integer> duplicates = numList.stream()
                .filter(element -> !set.add(element))
                .toList();
        duplicates.forEach(System.out::println);
    }



    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,5,1,4,5,8,9,6,7,3,9);
        findDuplicates(list);
    }
}
