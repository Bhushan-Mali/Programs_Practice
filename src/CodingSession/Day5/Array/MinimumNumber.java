package CodingSession.Day5.Array;

import java.util.Arrays;

public class MinimumNumber {
    public static void main(String[] args) {

        int[] numberArray = {2,11,5,9,7};
        int minNumber = Arrays.stream(numberArray)
                .min()
                .orElseThrow();
        System.out.println("Minimum element: "+minNumber);

    }
}
