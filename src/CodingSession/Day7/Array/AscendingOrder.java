package CodingSession.Day7.Array;

import java.util.Arrays;

public class AscendingOrder {

    public static void printInAscendingOrder(int[] arr) {
        int[] asceOrder = Arrays.stream(arr)
                .sorted()
                .toArray();

        for (int element : asceOrder) {
            System.out.println(element);
        }
    }

    public static void main(String[] args) {
        int[] numArray = {2,9,5,7,6,3,4,1,8};
        printInAscendingOrder(numArray);
    }
}
