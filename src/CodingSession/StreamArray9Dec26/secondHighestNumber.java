package CodingSession.StreamArray9Dec26;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

// Find second-highest element from an array
public class secondHighestNumber {
    public static void main(String[] args) {

        int[] arr = {50, 30, 10, 40, 20};

        int secondHighestNumber = Arrays.stream(arr)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow();

        System.out.println(secondHighestNumber);
    }
}

/*
    Logic:
        1. distinct() removes duplicates.
        2. boxed() converts to Integer stream.
        3. sorted(Comparator.reverseOrder()) sorts in descending order.
        4. skip(1) skips the highest number.
        5. findFirst() returns the second-highest number.
*/
