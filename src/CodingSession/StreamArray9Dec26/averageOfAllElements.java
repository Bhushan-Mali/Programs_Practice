package CodingSession.StreamArray9Dec26;

import java.util.Arrays;

// Find the average of array elements
public class averageOfAllElements {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        double average = Arrays.stream(arr)
                .average()
                .orElse(0);

        System.out.println(average);
    }
}
