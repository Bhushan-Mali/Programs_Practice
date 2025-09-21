package CodingSession.Day2;

import java.util.Arrays;
import java.util.stream.Stream;

/*convert array into stream*/
public class ArrayToStream {
    public static void main(String[] args) {

        int[] numbers = {2,5,3,4,6,3,7,8,6,9,5};

        Arrays.stream(numbers); //using Arrays.stream()
        Stream.of(numbers);     //using Stream.of()


    }
}
