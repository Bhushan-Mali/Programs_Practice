package CodingSession.StreamArray9Dec26;

import java.util.Arrays;

// count even numbers
public class countEvenNumbers {
    public static void main(String[] args) {

        int[] arr = {50, 30, 10, 40, 20};

        long totalCount = Arrays.stream(arr)
                .filter(even -> even % 2 == 0)
                .count();
    }

}
