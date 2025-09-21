package CodingSession.Day5.Array;

import java.util.Arrays;

public class SumOfAllElements {
    public static void main(String[] args) {

        int[] numArray = {2,11,5,9,7};
        int sum = Arrays.stream(numArray)
                .sum();
        System.out.println("Sum of all elements in array is: "+sum);
    }
}
