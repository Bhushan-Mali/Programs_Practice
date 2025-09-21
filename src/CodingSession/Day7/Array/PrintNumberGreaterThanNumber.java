package CodingSession.Day7.Array;

import java.util.Arrays;

public class PrintNumberGreaterThanNumber {

    public static void printNumberGreaterThanNumber(int[] arr, int num){
        int[] result = Arrays.stream(arr)
                .filter(number -> number > num)
                .toArray();

        for (int element: result){
            System.out.println(element);
        }
    }

    public static void main(String[] args) {
        int[] numArr = {1,2,3,4,5,6,7,8,9};
        printNumberGreaterThanNumber(numArr, 5);
    }
}
