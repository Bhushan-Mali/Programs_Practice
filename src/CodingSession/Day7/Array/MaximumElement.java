package CodingSession.Day7.Array;

import java.util.Arrays;

public class MaximumElement {

    public static void findMaximumValue(int[] arr) {
        int maximumNumber = Arrays.stream(arr).max().orElseThrow();
        System.out.println("Maximum number is: "+maximumNumber);
    }

    public static void main(String[] args) {
        int[] numArr = {1,2,3,4,5,6,7,8,9};
        findMaximumValue(numArr);
    }
}