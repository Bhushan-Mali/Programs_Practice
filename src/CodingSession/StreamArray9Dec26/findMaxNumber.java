package CodingSession.StreamArray9Dec26;

import java.util.Arrays;

// find maximum element from an array
public class findMaxNumber {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int maxNumber = Arrays.stream(arr)
                .max()
                .orElse(0);

        System.out.println(maxNumber);
    }

}
