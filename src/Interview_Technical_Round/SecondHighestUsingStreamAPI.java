package Interview_Technical_Round;

import java.util.*;

public class SecondHighestUsingStreamAPI {

    public static void main(String[] args) {

        int[] arr = {10, 55, 22, 68, 40, 68, 33};

        Optional<Integer> secondHighestNumber = Arrays.stream(arr)
                .distinct()
                .boxed()    // Convert IntStream to Stream<Integer> to use Comparator
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

        System.out.println(secondHighestNumber.get());

        List<Integer> listNumber = List.of(10, 55, 22, 68, 40, 68, 33);

        Optional<Integer> secondLargeNumber = listNumber.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

        System.out.println(secondLargeNumber.get());
    }
}
