package CodingSession.StreamArray9Dec26;

import java.util.Arrays;
import java.util.Optional;

// Find second-lowest element from an array
public class secondLowestNumber {
    public static void main(String[] args) {

        int[] arr = {50, 30, 10, 40, 20};

        int secondLowestNumber = Arrays.stream(arr)
                .distinct()
                .sorted()
                .skip(1)
                .findFirst()
                .orElseThrow();

        System.out.println(secondLowestNumber);
    }
}
