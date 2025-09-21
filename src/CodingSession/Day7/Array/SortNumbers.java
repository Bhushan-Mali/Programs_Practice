package CodingSession.Day7.Array;

import java.util.Arrays;

public class SortNumbers {
    public static void main(String[] args) {

        int[] numbers = {5,3,8,6,4,2,7,9,1,2,10};

        int[] sortedList = Arrays.stream(numbers)
                .sorted()
                .toArray();

        for (int element: sortedList) {
            System.out.println(element);
        }
    }
}
