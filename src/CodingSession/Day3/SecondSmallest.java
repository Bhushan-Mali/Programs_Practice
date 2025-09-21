package CodingSession.Day3;

import java.util.Arrays;
import java.util.OptionalInt;

public class SecondSmallest {
    public static void main(String[] args) {

        int[] numbers = {10,20,5,30,40,50};

        OptionalInt secondSmallest = Arrays.stream(numbers)
                .distinct()
                .sorted()
                .skip(1)
                .findFirst();

        System.out.println("Second smallest element is: "+secondSmallest.orElse(0));
    }
}
