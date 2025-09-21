package CodingSession.Day2;

import java.util.Arrays;

public class FindMaxNumber {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40};

        int max = Arrays.stream(numbers).max().orElseThrow();
        System.out.println("Maximum number from array is: "+max);
    }
}
