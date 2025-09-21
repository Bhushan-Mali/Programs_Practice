package CodingSession.Day7.Array;

import java.util.Arrays;
import java.util.Comparator;

public class DescendingOrder {

    public static void printInDescendingOrder(int[] arr) {
        int[] desceOrder = Arrays.stream(arr)
                .boxed()    //converts IntStream to Stream<Integer>
                .sorted(Comparator.reverseOrder())
                .mapToInt(Integer::intValue)    // converts Stream<Integer> to IntStream | Integer::intValue is a method reference that calls intValue() on each Integer converting it to int.
                .toArray();

        for (int element: desceOrder) {
            System.out.println(element);
        }
    }

    public static void main(String[] args) {
        int[] numArray = {2,9,5,7,6,3,4,1,8};
        printInDescendingOrder(numArray);
    }
}
