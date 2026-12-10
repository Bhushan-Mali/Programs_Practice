package CodingSession.StreamArray9Dec26;

import java.util.Arrays;

// find minimum number from an array
public class findMinimumNumber {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int minimumNumber = Arrays.stream(arr)
                .min()
                .orElse(0);

        System.out.println(minimumNumber);
    }
}
