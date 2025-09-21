package Stream;

import java.util.Arrays;
import java.util.stream.IntStream;

public class ReverseArray {
    public static void main(String[] args) {

        int[] numbers = {5,1,7,3,4,6,2,9};

        int[] reversedArray = IntStream.range(0, numbers.length)
                .map(i -> numbers[numbers.length - 1 - i])
                .toArray();

        for (int num : reversedArray) {
            System.out.println(num);
        }
    }
}

// IntStream.range(0, numbers.length) : Generates an ordered stream of int values from start (inclusive) to end (exclusive).
// map(i -> numbers[numbers.length - 1 - i]) : Maps each index to its corresponding element in reverse order.
// toArray() : Collects the result into an array.