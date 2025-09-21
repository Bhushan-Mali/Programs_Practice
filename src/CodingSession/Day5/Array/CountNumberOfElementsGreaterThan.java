package CodingSession.Day5.Array;

import java.util.Arrays;

public class CountNumberOfElementsGreaterThan {
    public static void main(String[] args) {

        int[] numArray = {2,11,5,9,7,55};
        int count = (int) Arrays.stream(numArray)
                .filter(num -> num > 5)
                .count();

        System.out.println("Count of number greater than 5 is: "+count);
    }
}
