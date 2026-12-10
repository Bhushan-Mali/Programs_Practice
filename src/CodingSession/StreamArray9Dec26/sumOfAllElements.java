package CodingSession.StreamArray9Dec26;

import java.util.Arrays;

// Find the sum of all array elements
public class sumOfAllElements {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int sum = Arrays.stream(arr)
                .sum();

        System.out.println(sum);
    }
}
