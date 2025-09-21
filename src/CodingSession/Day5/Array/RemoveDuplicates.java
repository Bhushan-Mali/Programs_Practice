package CodingSession.Day5.Array;

import java.util.Arrays;
import java.util.List;

public class RemoveDuplicates {

    public static void removeDuplicatesFromArray(int[] numArray){
        List<Integer> duplicates = Arrays.stream(numArray)
                .distinct()
                .boxed()
                .toList();
        duplicates.forEach(System.out::println);
    }

    public static void main(String[] args) {
        int[] numArray = {2,11,55,5,9,7,55,2,9,11};
        removeDuplicatesFromArray(numArray);
    }
}

/*
boxed(): converts primitive stream(IntStream, LongStream) to Stream<Integer>, Stream<Long>
useful when working with collection, generic operations
*/
