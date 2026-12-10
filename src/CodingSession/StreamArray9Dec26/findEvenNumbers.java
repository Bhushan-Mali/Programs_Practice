package CodingSession.StreamArray9Dec26;

import java.util.Arrays;

public class findEvenNumbers {

    public static void main(String[] args) {

        int[] arr = {10, 55, 22, 68, 40, 68, 33};

        int[] evenNumbers = Arrays.stream(arr)
                .filter(even -> even % 2 == 0)
                .toArray();

        System.out.println(Arrays.toString(evenNumbers));
    }
}
