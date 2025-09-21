package CodingSession.Day5.Array;

import java.util.*;

public class FindDuplicates {


    public static void findDuplicateElements(int[] arr){
        Set<Integer> set = new HashSet<>();
        List<Integer> duplicates = Arrays.stream(arr)
                .filter(element -> !set.add(element))
                .boxed()
                .toList();
        duplicates.forEach(element -> System.out.print(element+" "));
    }



    public static void main(String[] args) {
        int[] numArray = {10,20,30,10,90,50,30,40,90};
        findDuplicateElements(numArray);
    }
}
