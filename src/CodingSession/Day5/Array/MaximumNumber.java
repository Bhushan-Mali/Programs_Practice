package CodingSession.Day5.Array;

import java.util.Arrays;

public class MaximumNumber {
    public static void main(String[] args) {

        int[] numArray = {2,11,5,9,7};
        int maxNumber = Arrays.stream(numArray)
                .max()
                .orElseThrow();
        System.out.println("Maximum element: " + maxNumber);
    }
}
