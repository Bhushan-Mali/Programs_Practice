package CodingSession.Day5.Array;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Sorting {

    public static void AscendingSort(int[] arr){
        List<Integer> ascendingSort = Arrays.stream(arr)
                .sorted()
                .boxed()
                .toList();
        System.out.println("Ascending order: ");
        ascendingSort.forEach(element -> System.out.print(element+" "));
    }

    public static void DescendingSort(int[] arr){
        List<Integer> descendingSort = Arrays.stream(arr)
                .boxed()
                .sorted(Collections.reverseOrder())
                .toList();
        System.out.println("\nDescending order: ");
        descendingSort.forEach(element -> System.out.print(element+" "));
    }

    public static void main(String[] args) {
        int[] numArray = {10,30,50,70,40,20,60};
        AscendingSort(numArray);
        DescendingSort(numArray);
    }
}
/*
    boxed(): converts primitive stream(IntStream, LongStream) to Stream<Integer>, Stream<Long>
    useful when working with collection, generic operations
*/
