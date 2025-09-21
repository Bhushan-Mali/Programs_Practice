package CodingSession.Day3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;
import java.util.OptionalInt;

public class SecondHighest {
    public static void main(String[] args) {

        int[] numbers = {10,20,5,45,30,40,50};

        Optional<Integer> secondHighest = Arrays.stream(numbers)
                .distinct() //removes duplicate elements
                .boxed()    //convert int to Integer
                .sorted(Comparator.reverseOrder())
                .skip(1)    //skips element using provided index
                .findFirst();   //return first element

        System.out.println(secondHighest.get());
    }
}
