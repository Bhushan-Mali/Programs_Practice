package CodingSession.Day2;

import java.util.Arrays;

public class FindAverage {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40};

        double avg = Arrays.stream(numbers)
                .average().orElse(0);

        System.out.println("Average: " + avg);
    }
}
