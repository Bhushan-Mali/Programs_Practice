package CodingSession.StreamArray9Dec26;

import java.util.Arrays;

// sort element in ascending order
public class ascendingOrder {
    public static void main(String[] args) {

        int[] arr = {50, 30, 10, 40, 20};

        int[] ascendingOrder = Arrays.stream(arr)
                .sorted()
                .toArray();

        System.out.println(Arrays.toString(ascendingOrder));
    }
}
