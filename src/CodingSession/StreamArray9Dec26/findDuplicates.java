package CodingSession.StreamArray9Dec26;

import java.util.Arrays;
import java.util.HashSet;

// Find duplicate numbers from an array
public class findDuplicates {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 20, 40, 40, 50};

        HashSet<Integer> set = new HashSet<>();

        int[] duplicateNumbers = Arrays.stream(arr)
                .filter(duplicates -> !set.add(duplicates))
                .toArray();

        System.out.println(Arrays.toString(duplicateNumbers));
    }
}
