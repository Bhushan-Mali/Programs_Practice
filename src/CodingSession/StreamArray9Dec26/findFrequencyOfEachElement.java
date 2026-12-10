package CodingSession.StreamArray9Dec26;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

// Find the frequency of each element
public class findFrequencyOfEachElement {
    public static void main(String[] args) {

        Integer[] arr = {1, 2, 3, 2, 4, 1, 2};

        Map<Integer, Long> frequency = Arrays.stream(arr)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println(frequency);
    }
}

/*
    Logic:
        groupingBy()    groups identical numbers
        counting()      counts their occurrences.

    Note: This example uses Integer[] because Collectors.groupingBy() works on object streams.
*/
