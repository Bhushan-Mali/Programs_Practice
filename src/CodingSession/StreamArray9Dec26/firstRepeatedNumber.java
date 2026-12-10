package CodingSession.StreamArray9Dec26;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

// Find the first repeated element
public class firstRepeatedNumber {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 10, 20, 40, 10};

        Set<Integer> set = new HashSet<>();

        int firstRepeatedNumber = Arrays.stream(arr)
                .filter(n -> !set.add(n))
                .findFirst()
                .orElseThrow();

        System.out.println(firstRepeatedNumber);
    }
}

