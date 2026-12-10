package CodingSession.StreamArray9Dec26;

import java.util.Arrays;
import java.util.stream.IntStream;

// Merge two arrays and remove duplicates
public class mergeTwoArrays {
    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = {3, 4, 5, 6};

        int[] arr = IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2)).toArray();
        System.out.println(Arrays.toString(arr));
    }
}
