package CodingSession.Day5.Array;

import java.util.Arrays;
import java.util.Collections;

public class SecondLargestElement {

    public static void findSecondLargestElement(int[] arr){
        int secondLargest = Arrays.stream(arr)
                .distinct()     //removes duplicate element
                .boxed()
                .sorted(Collections.reverseOrder())
                .skip(1)
                .mapToInt(Integer::intValue)
                .findFirst()
                .orElseThrow();
        System.out.println("Second largest element is: "+secondLargest);
    }

    public static void main(String[] args) {
        int[] numArray = {2,11,55,5,9,7,55,2,9,11};
        findSecondLargestElement(numArray);
    }
}

/*
    mapToInt(Integer::intValue) : converts Stream<Integer> to primitive stream IntStream.
    extracts primitive (int) values from objects.
*/
